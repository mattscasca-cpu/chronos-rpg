from abc import ABC, abstractmethod
import httpx
from . import config

class AIProvider(ABC):
    @abstractmethod
    async def generate(self, user_message: str) -> str:
        raise NotImplementedError

class MockProvider(AIProvider):
    async def generate(self, user_message: str) -> str:
        return (
            "La stanza resta in silenzio per un istante. Il master prende nota "
            "della tua azione: “" + user_message + "”. "
            "Questa è una risposta dimostrativa: il prossimo passo sarà collegare "
            "un modello AI reale e la memoria persistente del mondo."
        )

class OpenAICompatibleProvider(AIProvider):
    async def generate(self, user_message: str) -> str:
        if not config.AI_API_KEY or not config.AI_MODEL:
            raise RuntimeError("Configura AI_API_KEY e AI_MODEL nel file .env")
        system_prompt = (
            "Sei il master narrativo di CHRONOS. Narra in modo immersivo e coerente. "
            "Non usare dadi, statistiche o menu di azioni. Rispetta le informazioni "
            "fornite e non inventare conoscenze dei personaggi. Per ora questa è "
            "una demo senza memoria persistente: non dichiarare di ricordare eventi "
            "non presenti nel contesto."
        )
        async with httpx.AsyncClient(timeout=90) as client:
            response = await client.post(
                f"{config.AI_BASE_URL}/chat/completions",
                headers={"Authorization": f"Bearer {config.AI_API_KEY}"},
                json={
                    "model": config.AI_MODEL,
                    "messages": [
                        {"role": "system", "content": system_prompt},
                        {"role": "user", "content": user_message},
                    ],
                    "temperature": 0.8,
                },
            )
            response.raise_for_status()
            data = response.json()
            return data["choices"][0]["message"]["content"]

def get_provider() -> AIProvider:
    if config.AI_PROVIDER == "mock":
        return MockProvider()
    if config.AI_PROVIDER == "openai_compatible":
        return OpenAICompatibleProvider()
    raise RuntimeError(f"Provider AI non supportato: {config.AI_PROVIDER}")
