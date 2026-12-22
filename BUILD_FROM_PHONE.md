# CHRONOS: compilare l'APK usando soltanto il telefono

Questa procedura usa GitHub Actions per compilare il progetto nel cloud. Non richiede Android Studio né un PC.

## Prima di iniziare
- Crea o usa un account GitHub.
- Scarica ed estrai sul telefono `chronos_android_build_package.zip` usando il gestore file.
- Per caricare la cartella come repository dal browser mobile può essere più semplice usare GitHub in modalità "Sito desktop".

## Caricare il progetto
1. Apri https://github.com e accedi.
2. Crea un nuovo repository, ad esempio `chronos-rpg`. Puoi lasciarlo Private.
3. Apri il repository e scegli **Add file > Upload files**.
4. Carica i file e le cartelle contenuti nello ZIP estratto. Assicurati che siano presenti sia `android/` sia `.github/workflows/android-apk.yml`.
5. Conferma con **Commit changes** sul ramo `main`.

Nota: GitHub via browser mobile può rendere scomodo il caricamento di molte cartelle. Se non riesci a selezionarle tutte, si può usare l'app GitHub o un client Git Android, oppure passare a un PC più avanti.

## Scaricare l'APK
1. Nel repository apri la scheda **Actions**.
2. Se richiesto, abilita GitHub Actions.
3. Apri il workflow **Build CHRONOS APK** e attendi che termini con il segno verde.
4. Apri l'esecuzione completata e vai alla sezione **Artifacts**.
5. Scarica `chronos-debug-apk`, estrai lo ZIP dell'artifact e troverai `app-debug.apk`.
6. Tocca l'APK sul telefono OPPO e segui la procedura di installazione Android. Se richiesto, abilita temporaneamente l'installazione da quella sorgente.

## Limite importante: collegamento al master online
L'APK attuale usa `http://10.0.2.2:8000`, che funziona con l'emulatore Android su PC, non con un telefono OPPO. Quindi la schermata può essere installata, ma la chat non raggiungerà il backend dal telefono finché non:
1. pubblichiamo il backend FastAPI su un host HTTPS;
2. configuriamo un provider AI e la relativa chiave sul server;
3. sostituiamo `BASE_URL` in `android/app/src/main/java/com/chronos/rpg/ChatRepository.kt` con l'URL HTTPS pubblico;
4. facciamo partire una nuova compilazione GitHub Actions.

Non inserire la chiave API del modello nell'app Android o nel repository GitHub. Deve restare come variabile segreta del servizio backend.

## Sicurezza e pubblicazione
L'APK generato da questo workflow è un APK di debug per test. Prima di distribuirlo ad altri serviranno una build release firmata, una configurazione di rete sicura, autenticazione, database persistente e controlli server-side.
