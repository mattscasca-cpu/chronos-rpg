# Generare l'APK CHRONOS

## Importante
Questo progetto è pronto per essere aperto e compilato in Android Studio, ma non contiene ancora un APK compilato. Per compilare serve Android SDK/Build Tools, che non sono presenti nell'ambiente in cui è stato preparato il progetto.

## 1. Aprire il progetto
1. Installa Android Studio sul PC.
2. Estrai `chronos_prototype.zip`.
3. In Android Studio scegli **Open** e seleziona la cartella `android`.
4. Attendi la sincronizzazione Gradle e installa gli SDK richiesti quando Android Studio li propone.

## 2. Compilare un APK di prova
1. Nel menu scegli **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
2. Attendi il completamento.
3. Android Studio mostrerà un avviso con il pulsante **Locate**.
4. L'APK di debug si trova normalmente in `android/app/build/outputs/apk/debug/app-debug.apk`.
5. Copia il file sul telefono OPPO e aprilo per installarlo. Se richiesto, autorizza l'installazione da quella sorgente.

## 3. Collegare il master online
La versione attuale punta a `http://10.0.2.2:8000`, indirizzo valido per l'emulatore Android e non per il telefono fisico.

Prima di installare sul tuo OPPO per giocare online, bisogna:
1. pubblicare il backend `backend/` su un servizio hosting HTTPS;
2. scegliere un provider AI compatibile e configurare la chiave API sul server;
3. modificare `BASE_URL` in `android/app/src/main/java/com/chronos/rpg/ChatRepository.kt` con l'indirizzo HTTPS pubblico del backend;
4. ricompilare l'APK.

Non mettere la chiave API AI nell'app Android: deve restare sul server.

## Stato attuale
- UI Android e chat: presenti.
- Backend FastAPI: presente.
- Risposta dimostrativa offline dal provider mock del backend: presente.
- Adattatore AI compatibile con API OpenAI: presente, da configurare sul server.
- Hosting pubblico, database persistente, generazione immagini e editor completo: da realizzare nelle prossime fasi.
