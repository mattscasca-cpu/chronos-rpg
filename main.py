from fastapi import FastAPI, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel, Field
from .providers import get_provider

app = FastAPI(title="CHRONOS API", version="0.1.0")

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],  # Development only; restrict before production.
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

class ChatInput(BaseModel):
    message: str = Field(min_length=1, max_length=8000)
    worldId: str = "demo-world"
    sessionId: str = "demo-session"

class ChatOutput(BaseModel):
    reply: str

@app.get("/health")
async def health():
    return {"status": "ok", "app": "CHRONOS"}

@app.post("/chat", response_model=ChatOutput)
async def chat(payload: ChatInput):
    try:
        provider = get_provider()
        reply = await provider.generate(payload.message)
        return ChatOutput(reply=reply)
    except Exception as exc:
        raise HTTPException(status_code=502, detail=str(exc))
