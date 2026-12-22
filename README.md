# CHRONOS — prototipo Android

Primo scheletro del progetto: app Android nativa (Kotlin + Jetpack Compose) e backend FastAPI con adattatore AI intercambiabile.

## Contenuto
- `android/`: progetto Android Studio.
- `backend/`: API FastAPI con provider mock e provider compatibile con API OpenAI.
- La prima versione usa il provider `mock` per poter provare l'interfaccia senza chiavi API.

## Requisiti
- Android Studio recente (Koala o successivo), JDK 17, Android SDK.
- Python 3.11+ per il backend.
- Per usare il modello AI: endpoint compatibile con OpenAI e relativa API key.

## Avvio backend
```bash
cd backend
python -m venv .venv
# Windows: .venv\Scripts\activate
# macOS/Linux: source .venv/bin/activate
pip install -r requirements.txt
cp .env.example .env
uvicorn app.main:app --reload --host 0.0.0.0 --port 8000
```
Apri `http://localhost:8000/docs` per provare le API.

Per il primo test lascia `AI_PROVIDER=mock`.
Per un endpoint compatibile con OpenAI imposta nel `.env`:
```env
AI_PROVIDER=openai_compatible
AI_BASE_URL=https://api.openai.com/v1
AI_API_KEY=la_tua_chiave
AI_MODEL=il-modello-scelto
```
Non inserire mai la chiave API nel codice Android.

## Avvio Android
1. Apri la cartella `android/` con Android Studio.
2. Attendi la sincronizzazione Gradle.
3. Avvia un emulatore Android.
4. L'app usa `http://10.0.2.2:8000/` per raggiungere il backend dal normale emulatore Android.
5. Avvia `Chronos` dal dispositivo.

Se usi un telefono fisico, modifica `BASE_URL` in `ChatRepository.kt` con l'indirizzo LAN del computer che esegue il backend. Telefono e computer devono essere sulla stessa rete.

## Stato del prototipo
Questa è una base di sviluppo, non una release pronta per Play Store. Al momento:
- la chat invia messaggi al backend;
- il provider mock risponde senza costi;
- è presente un adattatore per modelli compatibili con l'API OpenAI;
- la memoria è ancora temporanea e va sostituita con persistenza PostgreSQL/Supabase nella fase successiva;
- immagini AI, autenticazione, editor completo e salvataggi durevoli non sono ancora implementati.

## Prossimo traguardo
Implementare database e memoria strutturata: mondi, sessioni, personaggi, luoghi, relazioni, eventi e conoscenze, prima di ampliare il master narrativo.
