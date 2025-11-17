from fastapi import FastAPI
from pydantic import BaseModel

app = FastAPI()

class Appointment(BaseModel):
    id: int
    title: str

appointments = []
counter = 1

@app.post("/add")
def add_appointment(a: Appointment):
    global counter
    a.id = counter
    counter += 1
    appointments.append(a.dict())
    return a

@app.get("/list")
def list_appointments():
    return appointments

@app.get("/stats")
def stats():
    return {"total": len(appointments)}
