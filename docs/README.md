## Progetto di Elementi di Ingegneria del Software
-----------------------------------------------------

- [devi.danese@studenti.unipd.it](mailto:devi.danese@studenti.unipd.it)
- [davide.calo@studenti.unipd.it](mailto:davide.calo@studenti.unipd.it)
- [ludovico.speranza@studenti.unipd.it](mailto:ludovico.speranza@studenti.unipd.it)
- [fabio.pasta@studenti.unipd.it](mailto:fabio.pasta@studenti.unipd.it)

# **Manuale di Gioco - Klotski**

Benvenuto nel manuale di Klotski, un intrigante gioco di logica e strategia! Klotski è un gioco di puzzle in cui l'obiettivo principale è spostare le pedine all'interno di una scacchiera al fine di liberare una pedina specifica. Questo manuale ti guiderà attraverso le regole del gioco, l'obiettivo, le pedine e le strategie di gioco.

### **Obiettivo del Gioco**

L'obiettivo di Klotski è liberare una pedina specifica, in particolare quella quadrata di colore rosso,  spostando le altre pedine sulla scacchiera. Questa pedina si trova all'interno di una struttura composta da altre pedine, devi trovare il modo di spostare le pedine ostacolanti in modo tale da creare un percorso libero per portarla fino all'uscita della scacchiera.

### **Le Pedine**

Nel gioco Klotski, ci sono diverse pedine, ognuna con una forma e una dimensione specifica. Le pedine possono essere di diversi tipi, ad esempio:

- Pedina quadrata: Ne abbiamo di due tipi, quadrata piccola e quadrata grande, la prima occupa un solo spazio nella scacchiera, mentre la seconda ne occupa 4 ed è proprio quest’ultima che dovrai far uscire dalla griglia.
- Pedina rettangolare: Questa pedina è di forma rettangolare e occupa due spazi adiacenti nella scacchiera, in orizzontale o verticale.

Le pedine possono essere spostate solo in orizzontale o in verticale solo però negli spazi vuoti. Non è possibile spostare le pedine diagonalmente.

### **La Scacchiera**

![Untitled](img/board.png?raw=true)

Il gioco Klotski viene giocato su una scacchiera rettangolare 5x4. Ogni casella della scacchiera può ospitare una sola pedina alla volta. Alcune caselle sono occupate da pedine all'inizio del gioco, creando una configurazione iniziale. Devi utilizzare queste pedine per spostare il quadrato grande rosso verso l'uscita in basso alla scacchiera. Per muovere una pedina dovrai selezionarla con la freccetta del mouse e trascinarla nella direzione desiderata.

### **Regole di Movimento**

Le regole di movimento nel gioco Klotski sono relativamente semplici:

- Puoi spostare una pedina solo se c'è spazio libero nella direzione in cui desideri spostarla.
- Non puoi sovrapporre o saltare pedine durante il movimento. Solo un'intera pedina può essere spostata alla volta.
- Le pedine possono essere spostate solo in orizzontale o in verticale, di una posizione alla volta.

Tieni presente che le pedine possono essere bloccate o intrappolate in determinate configurazioni. Potrebbe essere necessario pianificare attentamente i tuoi movimenti per liberare le pedine bloccate e raggiungere l'obiettivo del gioco.

### **Strategie di Gioco**

Ecco alcune strategie utili per affrontare i puzzle di Klotski:

- Esplora le possibilità: Esamina attentamente la configurazione iniziale della scacchiera e prova diverse combinazioni di spostamenti per liberare il quadrato grande rosso. Potresti dover tornare indietro e riprovare alcune mosse per trovare la soluzione migliore.
- Muovi le pedine più grandi per prime: Spesso, spostare le pedine più grandi può aprirti la strada per liberare le pedine più piccole. Concentrati sul liberare spazio per il quadrato grande rosso.
- Considera le conseguenze a lungo termine: Prima di fare una mossa, pensa alle possibili conseguenze future. Spostare una pedina potrebbe liberare uno spazio per un'altra pedina, ma potrebbe anche bloccare altre pedine. Pianifica con attenzione per evitare di raggiungere configurazioni di blocco.

Ricorda che Klotski è un gioco di logica e strategia che richiede pazienza e pensiero critico. Non scoraggiarti se incontri ostacoli lungo il percorso. Continua a esplorare diverse strategie e tieni presente che la pratica porterà alla perfezione.

Buon divertimento e buona risoluzione dei puzzle di Klotski!

# Progetto

| Nome | Versione | Desrizione |
| --- | --- | --- |
| Java | 20.0.1 | Ambiente e linguaggio di programmazione utilizzato per sviluppare l’applicazione. |
| JavaSwing | 1.0.3 | Piattaforma per lo sviluppo di applicazioni client, basata su Java, poi sostituita da JavaFX |
| JUnit | 5.9.1 | Framework per il testing automatico di classi Java. |

### **Descrizione del Progetto**

Klotski è un'applicazione software che permette di giocare al famoso gioco di puzzle Klotski sul tuo computer. Il gioco Klotski consiste nel liberare una pedina specifica, spostando le altre pedine sulla scacchiera. L'obiettivo è trovare la sequenza di mosse corretta per liberare il quadrato grande e rosso.

### **Installazione e Avvio**

Per installare e avviare l'applicazione Klotski, segui i seguenti passaggi:

- Requisiti di sistema:
    - Assicurati di avere installato Java Development Kit (JDK) versione 17 o successiva sul tuo computer.
- Download del codice sorgente:
    - Apri questo [progetto github](https://github.com/lvdoviko/progetto-ottimizzato-) per scaricare la repository da avviare con il tuo IDE.
    - Se vuoi compilare da IDE, attendi che Maven scarichi le dipendenze necessarie (Junit)
- Avvio da Windows senza scaricare il repository:
    - Scarica questo [jar file](https://github.com/lvdoviko/progetto-ottimizzato-/blob/main/bin/klotski.jar?raw=true).
    - Dopo il download, puoi avviare l'applicazione Klotski facendo doppio clic sull'icona del file jar.
- Installazione per MacOS senza scaricare repository:
    - Scarica questo [jar file](https://github.com/lvdoviko/progetto-ottimizzato-/blob/main/bin/klotski.jar?raw=true).
    - Dopo il download, puoi avviare l'applicazione Klotski facendo doppio clic sull'icona dell'applicazione.
        
        Nel caso in cui dovesse apparire il messaggio “Impossibile aprire edids.jar perché proviene da uno sviluppatore non identificato.” procedi cliccando sopra il file “edids.jar” tenendo premuto il tasto Ctrl (“control”). In seguito verrà aperta una finestra con scritto “macOS non può verificare lo sviluppatore di edids.jar. Confermi di volerlo aprire?”, a questo punto clicca su “Apri”. Puoi aprire l'app in futuro semplicemente facendo doppio clic su di essa, poiché è stata contrassegnata come un'eccezione alle impostazioni sulla sicurezza, simile a un'app autorizzata.
        

### **Ambienti di Esecuzione e Vincoli**

Klotski è stato sviluppato utilizzando Java e può essere eseguito su piattaforme compatibili con Java, tra cui Windows, macOS e Linux.

Per eseguire correttamente l'applicazione Klotski, è necessario avere installato Java Development Kit (JDK) versione 17 o successiva. Verifica la versione di Java installata sul tuo sistema utilizzando il comando java -version dal terminale o prompt dei comandi. Se la versione di Java non è compatibile, è consigliato aggiornare alla versione corretta dal sito ufficiale di java prima di avviare l'applicazione Klotski.

### **Librerie Riutilizzate**

Nel progetto di Klotski, sono state utilizzate alcune librerie per semplificare lo sviluppo dell'applicazione. Le librerie riutilizzate includono:

- Java Swing: Klotski utilizza Java Swing per la creazione dell'interfaccia grafica del gioco. Java Swing offre un insieme di componenti e strumenti per la creazione di interfacce utente interattive e moderne. Come gruppo, abbiamo scelto di utilizzare Java Swing per il nostro progetto poiché ci ha permesso di portare valore al termine di ogni sprint, sfruttando la nostra conoscenza pregressa di tale tecnologia.
- JUnit: Per garantire la qualità del codice e facilitare i test automatizzati, Klotski utilizza JUnit, un framework di test unitari per Java. JUnit consente di scrivere e eseguire test per verificare il corretto funzionamento delle varie componenti del gioco.

È importante notare che Klotski fa uso di queste librerie per migliorare l'efficienza dello sviluppo e fornire una migliore esperienza utente. Tuttavia, durante l'installazione dell'applicazione Klotski, le librerie necessarie verranno automaticamente incluse nel pacchetto di installazione, pertanto non è necessario preoccuparsi di installarle separatamente.

### Configurazioni di partenza

Sono presenti 4 bottoni contenenti 4 diverse configurazioni iniziali di gioco le quali sono state caricate in maniera statica all’interno del codice e non vengono dunque generate in maniera randomica dal programma, inoltre il cambio di configurazione comporta un conseguente azzeramento delle mosse.

### Reset

Con il pulsante reset è possibile tornare indietro alla configurazione iniziale scelta con il conseguente azzeramento delle mosse.

### Back (UNDO)

Attraverso l’apposito pulsante, è possibile l'annullamento di una mossa effettuata, grazie a un meccanismo che comporta la rimozione della configurazione più recente dalla cronologia e la successiva visualizzazione di quella precedente.

### Best move

Tramite l’apposito bottone, è possibile fare eseguire al gioco la miglior mossa possibile partendo dallo stato in cui si trova la partita. La classe `Solver` implementa un algoritmo per risolvere il gioco Klotski. Il metodo `bestMove` restituisce la migliore mossa per una configurazione di gioco fornita. Se la mappa `db` non contiene la mossa per la configurazione, viene chiamato il metodo `findSolutions`, per cercare le soluzioni, il quale esplora le diverse configurazioni di gioco, cercando di trovare mosse vincenti che vengono successivamente memorizzate nella mappa `db`.

### Metti in pausa

Tramite il bottone “Metti in pausa”, lo stato corrente del gioco viene salvato in un file `salvataggio.klotski` e l’utente viene reindirizzato nella home iniziale dove può scegliere se riprendere la partita appena interrotta o iniziarne una nuova.

### Riprendi partita

Possibilità di caricare lo stato di gioco precedentemente salvato. Vengono ricaricati i dati della partita presenti nel `salvataggio.klotski` in seguito all’esecuzione del pulsante “Metti in pausa”. 

### Counter delle mosse effettuate

E’ presente un "counter" per il conteggio delle mosse di una partita, il quale corrisponde alla dimensione dello storico senza tenere conto della configurazione iniziale (segue questa logica per tutte le altre funzionalità). 

# Design Patterns

# GRASP

### ***Controller***

La classe `GameUI` è stata progettata seguendo il design pattern Controller. La classe `GameUI` stessa funge da controller ossia un oggetto che si occupa della comunicazione tra interfaccia grafica e sistema.

Implementa l'interfaccia `ActionListener` per gestire gli eventi generati dagli elementi UI, come i clic sui pulsanti.

I metodi di gestione degli eventi, come `actionPerformed`, sono responsabili di interpretare le azioni dell'utente e agire di conseguenza.

Ad esempio, quando l'utente fa clic su un pulsante, il controller avvia azioni come la selezione di una configurazione, l'esecuzione di una mossa o il salvataggio del gioco.

***High Cohesion***

Le classi nel software sono state progettate con un'attenzione particolare per rappresentare in modo accurato concetti distinti e indipendenti.

# GoF

### *Observer*

La classe `Piece` è stata realizzata utilizzando il design pattern `Observer`, in quanto i listener vengono aggiunti tramite il metodo `addMovedPieceListener()`, che registra un oggetto `MovedPieceListener` interessato agli eventi di spostamento delle pedine. Quando un evento di spostamento si verifica, il metodo `fireMovedPieceEvent()` viene chiamato per notificare tutti i listener registrati, chiamando il metodo `pieceMoved()` su ciascun listener. Questo permette agli oggetti esterni interessati di essere informati sugli spostamenti delle pedine e intraprendere eventuali azioni necessarie.

Quindi, la classe `Piece` utilizza il design pattern `Observer` per implementare la notifica degli eventi di spostamento delle pedine ai listener registrati.

### *Composite*

La classe `PieceUI` estende la classe `JButton` e implementa l'interfaccia `MouseListener` e `MovedPieceListener`. Questo suggerisce l'utilizzo del pattern Composite, in cui gli oggetti possono essere trattati come alberi, e le classi componenti (come `PieceUI`) possono avere componenti figlio (ad esempio, un pulsante può contenere un'immagine).

# SPECIFICHE

![UseCases.svg](img/UseCases.svg)


| Use case | Avvio |
| --- | --- |
| Brief description | L'utente avvia il gioco |
| Actor | Utente |
| Basic flow | L'utente preme il tasto "Nuova partita". |
| Alternative flow | Viene mostrato un messaggio di errore. |
| Precondition | Il gioco è stato installato correttamente. |
| Postcondition | Viene visualizzata la schermata principale. |
| Extensions points | Viene richiesta l’autenticazione user/password per caricare le opzioni personalizzate. |

| Use case | Scelta della configurazione |
| --- | --- |
| Brief description | L'utente può selezionare una configurazione specifica tra quelle disponibili. |
| Actor | Utente |
| Basic flow | L'utente seleziona una delle 3 configurazioni iniziali disponibili. |
| Alternative flow | - |
| Precondition | L'utente ha avviato il gioco e ha accesso alla schermata di selezione. |
| Postcondition | Il sistema carica la configurazione selezionata e la visualizza. |
| Extensions points | - |

| Use case | Play |
| --- | --- |
| Brief description | L'utente inizia a risolvere il rompicapo. |
| Actor | Utente |
| Basic flow | L'utente effettua mosse. |
| Alternative flow | • Il pezzo non si muove • WIN |
| Precondition | Il gioco deve essere stato avviato |
| Postcondition | Il pezzo si sposta seguendo le regole del gioco |
| Extensions points | Viene mostrata un’animazione |

| Use case | Win |
| --- | --- |
| Brief description | L'utente vince. |
| Actor | Utente |
| Basic flow | L'utente porta il pezzo cardine in basso al centro (posizione vincente). |
| Alternative flow | L'utente effettua una mossa che non permette di vincere. |
| Precondition | L'utente dev'essere a una mossa dalla vittoria. |
| Postcondition | La board viene resettata nella configurazione predefinita.,Il contatore delle mosse torna a 0. |
| Extensions points | Viene mostrata un’animazione |

| Use case | Back (UNDO) |
| --- | --- |
| Brief description | L'utente annulla l’ultima mossa eseguita. |
| Actor | Utente |
| Basic flow | L'utente preme il tasto "Back" e torna alla configurazione precedente l'ultima mossa. |
| Alternative flow | INIZIO GIOCO: viene mostrato un messaggio di errore. |
| Precondition | Deve essere stata eseguita almeno una mossa |
| Postcondition | - |
| Extensions points | - |

| Use case | Reset |
| --- | --- |
| Brief description | La partita viene riavviata. |
| Actor | Utente |
| Basic flow | L'utente ricomincia la partita attraverso la pressione del tasto "Reset". |
| Alternative flow | L'utente non compie mosse. Il tasto "Reset" in questo caso non ha effetto. |
| Precondition | Il gioco deve essere stato avviato. |
| Postcondition | Viene ripristinato lo stato iniziale del gioco. |
| Extensions points | Il comando viene visualizzato solo durante la mossa e dopo la prima mossa |

| Use case | Salva, Carica, Metti in pausa |
| --- | --- |
| Brief description | Il gioco viene fermato nello stato corrente.,L'utente riprende a giocare. |
| Actor | Utente |
| Basic flow | L'utente attraverso il tasto "Metti in pausa",salva automaticamente la configurazione corrente.,L'utente preme il tasto "Riprendi partita", e torna a giocare con la configurazione precedentemente salvata. |
| Alternative flow | IOException: viene mostrato un messaggio di errore |
| Precondition | Il gioco deve essere stato avviato.,L'utente deve aver messo in pausa il gioco. |
| Postcondition | L'utente visualizza la schermata iniziale di gioco che include il tasto "Riprendi partita". |
| Extensions points | Salvare su DB online |

| Use case | Best move |
| --- | --- |
| Brief description | Permette all'utente di visualizzare la migliore mossa da effettuare per avvicinarsi alla vittoria. |
| Actor | Utente |
| Basic flow | L'utente preme il tasto "Best move" e viene effettuata la mossa migliore da fare per lo stato corrente. |
| Alternative flow | - |
| Precondition | Il gioco deve essere stato avviato |
| Postcondition | Viene spostato il pezzo ed incrementato il counter mosse. |
| Extensions points | - |

# Documentazione di Design

## Domain model

![DomainModel.svg](img/DomainModel.svg)

## Design Class Model

![ClassDiagram.svg](img/ClassDiagram.svg)

# SEQUENCE DIAGRAM

- **System sequence diagram**

```mermaid
sequenceDiagram

participant Player as "Utente" 
participant Game as "Gioco"

Player ->> Game: mostra la schermata iniziale 
alt click su [Nuova partita]
		Player ->> Game: nuova partita 
else click su [Riprendi partita]
		Player ->> Game: riprendi partita 
end
Game -->> Player: Mostra schermata di gioco

alt click + drag su un pezzo
		Player ->> Game: muovi(pezzo, direzione) 
		alt mossa invalida
				Game -->> Player: alert "Cannot move" 
		else
				Game -->> Player: aggiorna board 
		end

opt mossa vincente
		Game -->> Player: animazione
end

else Nuova configurazione
		Player ->> Game: Configurazione x
		Game -->> Player: Mostra nuova configurazione

else undo
		Player ->> Game: Annulla ultima mossa 
		Game -->> Player: Aggiorna board 
		Game -->> Player: Aggiorna contatore

else reset
		Player ->> Game: Reset
		Game -->> Player: Mostra configurazione iniziale 
		Game -->> Player: azzera contatore

else Best move
		Player ->> Game: Best move
		Game -->> Player: aggiorna board con mossa migliore

else Pause
		Player ->> Game: Pause
		Game -->> Player: Salva configurazione 
		Game -->> Player: Mostra schermata iniziale
end
```

## Internal sequence diagram

### bestMove()

```mermaid

sequenceDiagram
participant GameUI as GameUI
  participant Solver as Solver
  participant Database as Database

  GameUI ->> Solver: bestMove(config: String)
  activate Solver
  activate Database

  Solver ->> Database: get(config)
  Database -->> Solver: ret

  alt ret is null
    Solver ->> Solver: findSolutions(config)
    Solver ->> Database: add(findSolutions(config))
    Solver ->> Database: get(config)
    activate Database
    Database -->> Solver: ret
    Solver-->> GameUI: ret
  else ret is not null
    Solver -->> GameUI: ret
  end

  deactivate Solver
  deactivate Database
```

### load()

```mermaid
sequenceDiagram
  participant User as User
  participant GameUI as GameUI
  participant BoardUI as BoardUI
  participant Board as Board
  participant FileInputStream as FileInputStream
  participant ObjectInputStream as ObjectInputStream

  User ->> GameUI: Clicks on "Load" button
  GameUI ->> GameUI: load()
  GameUI ->> FileInputStream: Create new instance
  GameUI ->> ObjectInputStream: Create new instance
  GameUI ->> FileInputStream: Call read method
  FileInputStream ->> ObjectInputStream: Forward file input stream
  ObjectInputStream ->> Board: Deserialize object
  GameUI ->> BoardUI: Create new instance with deserialized board
  GameUI ->> BoardUI: Replace current BoardUI
  GameUI ->> GameUI: Show "GAME" panel
  GameUI ->> GameUI: Reload counter
  GameUI ->> GameUI: Disable undo button if necessary
```

### reloadConfiguration()

```mermaid
sequenceDiagram
  participant User as User
  participant GameUI as GameUI
  participant BoardUI as BoardUI

  User ->> GameUI: Clicks on configuration button
  GameUI ->> GameUI: Set startConfig with new configuration
  GameUI ->> BoardUI: Create new BoardUI with config
  GameUI ->> GameUI: Call replaceBoard with new BoardUI
  GameUI ->> BoardUI: Attach MovedPieceListener
  GameUI ->> GameUI: Call reloadCounter
  GameUI ->> GameUI: Enable/Disable undoButton
  GameUI ->> GameUI: Show GAME panel
  GameUI ->> BoardUI: Draw new BoardUI
```

### reset()

```mermaid
sequenceDiagram
    title GameUI - reset Sequence Diagram

    participant GameUI
    participant BoardUI
    participant Board

    GameUI->>GameUI: reset()
    GameUI->>BoardUI: reloadConfiguration(startConfig)
    activate GameUI
    activate BoardUI
    GameUI->>BoardUI: getBoard()
    BoardUI->>Board: reset()
    activate Board
    Board-->>BoardUI: ret
    BoardUI-->>GameUI: newBoard
    GameUI->>GameUI: replaceBoard(newBoard)
    GameUI->>GameUI: reloadCounter()
    GameUI->>GameUI: undoButton.setEnabled(false)
    deactivate GameUI
    deactivate BoardUI
    deactivate Board
```

### saveAndPause()

```mermaid
sequenceDiagram
  participant GameUI as GameUI
  participant BoardUI as BoardUI

  GameUI ->> GameUI: saveAndPause()
  GameUI ->> BoardUI: save()
  GameUI -->> GameUI: Pause game
```

### undo()

```mermaid
sequenceDiagram
    participant User
    participant Board
    participant Move
    participant Piece

    User->>Board: undo()
    activate Board

    alt moves not empty
        Board->>Board: moves.empty()
        Board->>Board: moves.pop()
        activate Move
        Board->>Move: getPiece()
        activate Piece
        Piece->>Move: move(opposite)
        deactivate Piece
        deactivate Move
        Board-->>User: true
    else moves empty
        Board-->>User: false
    end

    deactivate Board
```

# System Test Reports

Tutti i System test sono stati effettuati con Sistema operativo: Windows 10, MacOS Monteray 12.1

***1. Avvio del gioco***

| Summary            | Verificare che il gioco klotski si avvii correttamente utilizzando la configurazione iniziale prevista                                                                                                                                                                                                                                                                                                                                                                                                         |
|--------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Test Case Design   | - Test di avvio del gioco senza errori  <br> - Test di verifica della corretta configurazione iniziale                                                                                                                                                                                                                                                                                                                                                                                                         |
| Pre-Condition      | - Il sistema è stato correttamente installato e configurato. <br> - La configurazione iniziale del gioco klotski è stata impostata correttamente.                                                                                                                                                                                                                                                                                                                                                              |
| Post-Condition     | Il gioco klotski si avvia senza errori utilizzando la configurazione iniziale prevista.                                                                                                                                                                                                                                                                                                                                                                                                                        |
| Test Scripts       | Test di avvio del gioco senza errori: <br> + Aprire l'applicazione del gioco klotski. <br> + Fare clic sul pulsante "Nuova partita". <br> + Verificare che il gioco si avvii senza errori e la schermata di gioco venga visualizzata correttamente.  <br> Test di verifica della corretta configurazione iniziale: <br> + Aprire l'applicazione del gioco klotski. <br> + Verificare che la configurazione iniziale del gioco, compresi i pezzi e la loro posizione, corrisponda alla configurazione prevista. |
| Execution Reports: | Test di avvio del gioco senza errori: ✅Passato  <br> Test di verifica della corretta configurazione iniziale: ✅Passato                                                                                                                                                                                                                                                                                                                                                                                         |


***2. Scelta configurazione***

| Summary                      | Verificare che l'utente possa selezionare correttamente la configurazione iniziale desiderata per il gioco Klotski                                                                                                                                                                                                                               |
|------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Test Case Design             | - Test di selezione della configurazione 1 <br>  - Test di selezione della configurazione 2 <br> - Test di selezione della configurazione 3 <br> - Test di selezione della configurazione 4                                                                                                                                                      |
| Pre-Condition                | Il sistema è stato correttamente avviato ed è stato scelto “Nuova partita”                                                                                                                                                                                                                                                                       |
| Post-Condition               | La configurazione iniziale selezionata dall'utente viene applicata correttamente al gioco klotski.                                                                                                                                                                                                                                               |
| Test Scripts                 | Test di selezione di una configurazione iniziale valida: <br> + Aprire l'applicazione del gioco klotski. <br>+ Scegliere nuova partita. <br>         Selezionare una configurazione iniziale valida tra quelle disponibili a sinistra. <br>         Verificare che la configurazione selezionata venga applicata correttamente al gioco klotski. |
| Test Case Execution Reports: | Di seguito sono riportati i risultati dell'esecuzione dei test case: <br> - Test di selezione della configurazione 1: ✅Passato <br> - Test di selezione della configurazione 2: ✅Passato  <br> - Test di selezione della configurazione 3: ✅Passato <br> - Test di selezione della configurazione 4: ✅Passato                                    |

***3. Gioca***

| Summary           | Verificare che la funzione di gioca consenta al giocatore di muovere i pezzi sulla board rispettando le regole di non uscita dalla board e di non sovrapporre i pezzi.                                                                                                                                                                                       |
|-------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Test Case Design  | - Test di movimento valido di un pezzo all'interno della board <br>- Test di movimento che porta il pezzo fuori dalla board <br>- Test di sovrapposizione tra pezzi                                                                                                                                                                                          |
| Pre-Condition     | Il sistema è stato correttamente avviato ed è stato scelto “Nuova partita”                                                                                                                                                                                                                                                                                   |
| Post-Condition    | Dopo il movimento dei pezzi, la board si trova in uno stato valido, senza pezzi sovrapposti e senza pezzi fuori dalla board.                                                                                                                                                                                                                                 |
| Test Scripts      | Test di movimento valido di un pezzo all'interno della board:<br>+Avviare una partita nel gioco klotski, quindi scegliere “Nuova partita”<br>+        Scegliere un pezzo valido e una direzione di movimento valida.<br>+        Effettuare il movimento del pezzo.<br>+        Verificare che il pezzo si sia spostato correttamente nella nuova posizione. |
|                   | Test di movimento che porta il pezzo fuori dalla board:<br>+ Continuare il test di prima<br>+  Scegliere un pezzo valido e una direzione di movimento che porti il pezzo fuori dalla board.<br>+ Verificare che il movimento non venga eseguito e che il pezzo rimanga nella posizione originale.                                                            |
|                   | Test di sovrapposizione tra pezzi:<br>+Continuare il test di prima<br>+Scegliere un pezzo e muoverlo verso un altro pezzo<br>+ Verificare che il movimento non venga eseguito e che il pezzo rimanga nella posizione originale.                                                                                                                              |
| Execution Reports | Test di movimento valido di un pezzo all'interno della board: ✅Passato<br>Test di movimento che porta il pezzo fuori dalla board: ✅Passato<br>Test di sovrapposizione tra pezzi: ✅Passato                                                                                                                                                                    |

***4. Vincita***

| Summary                      | Verificare che quando il pezzo 2x2 raggiunge la posizione in basso in centro viene visualizzato il messaggio di partita vinta. Il click sulla schermata di vittoria riapre la schermata di avvio gioco.                                                                                                                 |
|------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Test Case Design             | - Test vincita<br>- Test riavvio.                                                                                                                                                                                                                                                                                       |
| Pre-Condition                | - Il gioco Klotski è in esecuzione su una nuova partita<br>- Il giocatore ha completato con successo tutte le mosse necessarie per raggiungere la condizione di vittoria.                                                                                                                                               |
| Post-Condition               | - L'animazione di fuochi d'artificio con il messaggio "YOU WIN” viene avviata correttamente.                                                                                                                                                                                                                            |
| Test Scripts                 | 1. Avviare il gioco Klotski.<br>2. Effettuare tutte le mosse necessarie per raggiungere la condizione di vittoria.<br>3. Verificare che la schermata di fine gioco venga visualizzata correttamente con il messaggio "Hai vinto!".<br>4. Verificare che l'animazione di fuochi d'artificio venga avviata correttamente. |
| Test Case Execution Reports: | - Test vincita: ✅ Passato<br>- Test riavvio: ✅ Passato                                                                                                                                                                                                                                                                  |

***5. Back (UNDO)***

| Summary                      | Verificare che la pressione del tasto "Back" annulla l’ultima mossa del gioco.                                                                                                                                                                                                                                                                                                                                                                                            |
|------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Test Case Design             | - Test Undo senza aver effettuato mosse<br>- Test Undo senza dopo effettuato mosse                                                                                                                                                                                                                                                                                                                                                                                        |
| Pre-Condition                | Il gioco Klotski è in esecuzione su una nuova partita                                                                                                                                                                                                                                                                                                                                                                                                                     |
| Post-Condition               | Dopo l'annullamento delle mosse, lo stato del gioco Klotski deve tornare al momento immediatamente precedente all'ultima mossa effettuata. Se eseguito l’undo, il contatore deve diminuire di una mossa.                                                                                                                                                                                                                                                                  |
| Test Scripts                 | - Test Undo senza aver effettuato mosse:<br>   Avviare una partita nel gioco klotski, quindi scegliere “Nuova partita”<br>   Premere il pulsante Back<br>   Verificare che non viene mosso alcun pezzo<br><br>- Test Undo senza dopo effettuato mosse:<br>   Continuare la partita precedente<br>   Effettuare una mossa<br>   Premere il pulsante Back<br>   Verificare che il pezzo torna alla posizione precedente<br>   Verificare che il contatore diminuisce di uno |
| Test Case Execution Reports: | - Test Undo senza aver effettuato mosse: ✅ Passato<br>- Test Undo senza dopo effettuato mosse: ✅ Passato                                                                                                                                                                                                                                                                                                                                                                  |

***6. Reset***

| Summary                      | Verificare se la funzionalità di reset del gioco Klotski funziona correttamente. Il gioco deve riavviarsi con l’ultima configurazione scelta                                                                                                                                                                                                                                                                                                                                                                                                            |
|------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Test Case Design             | - Test da configurazione di default<br>- Test con altra configurazione                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| Pre-Condition                | L'applicazione Klotski è avviata correttamente. La configurazione di gioco è stata caricata correttamente                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| Post-Condition               | Il gioco viene ripristinato alla configurazione iniziale. Le mosse effettuate precedentemente sono annullate. Il contatore delle mosse viene azzerato.                                                                                                                                                                                                                                                                                                                                                                                                  |
| Test Scripts                 | - Test da configurazione di default<br>   Avviare l'applicazione Klotski.<br>   Effettuare qualche mossa<br>   Premere il tasto di reset.<br>   Verificare che la board di gioco torni alla configurazione iniziale.<br>   Caricare una configurazione di gioco diversa da quella iniziale.<br><br>- Test con altra configurazione<br>   Continuare la partita precedente<br>   Caricare la configurazione 3<br>   Effettuare qualche mossa<br>   Premere il tasto di reset.<br>   Verificare che la board di gioco torni alla configurazione iniziale. |
| Test Case Execution Reports: | - Test da configurazione di default: ✅ Passato<br>- Test con altra configurazione: ✅ Passato                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

***7. Metti in Pausa - Salva e ripristina lo stato***

| Summary                      | L'obiettivo dei test è verificare che la funzione di pausa del gioco consenta al giocatore di salvare lo stato corrente e ripristinarlo in un secondo momento.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
|------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Test Case Design             | - Test di pausa durante una partita in corso<br>- Test di ripristino dello stato da una pausa<br>- Test di ripristino al riavvio dell’applicazione                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| Pre-Condition                | Il gioco klotski è stato correttamente avviato.<br>È in corso una partita.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| Post-Condition               | Dopo il ripristino dello stato, il gioco ritorna al punto esatto in cui è stato interrotto.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| Test Scripts                 | - Test di pausa durante una partita in corso:<br>   Avviare una partita nel gioco klotski.<br>   Durante la partita, fare clic sul pulsante di pausa.<br>   Verificare che il gioco si metta in pausa e venga visualizzata una schermata di avvio.<br>   Verificare che lo stato corrente della partita sia correttamente salvato.<br><br>- Test di ripristino dello stato da una pausa:<br>   Dopo aver effettuato il test di pausa, fare clic sul pulsante Carica partita.<br>   Verificare che il gioco riprenda esattamente dal punto in cui è stato interrotto, con lo stato corrente correttamente ripristinato.<br><br>- Test di ripristino al riavvio dell’applicazione<br>   Dopo aver verificato i punti precedenti, chiudere l’applicazione<br>   Riaprire l’applicazione<br>   Premere il pulsante Carica partita<br>   Verificare che il gioco riprenda esattamente dal punto in cui è stato interrotto, con lo stato corrente correttamente ripristinato. |
| Test Case Execution Reports: | - Test di pausa durante una partita in corso: ✅ Passato<br>- Test di ripristino dello stato da una pausa: ✅ Passato su Windows<br>⛔ Problemi su MacOS (avviando da file jar)<br>- Test di ripristino al riavvio dell’applicazione:  ✅ Passato su Windows<br>⛔ Problemi su MacOS (avviando da file jar)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |

***8. Best move***

| Summary                      | Verificare che la funzione di mossa migliore del computer selezioni correttamente la mossa ottimale da eseguire.                                                                                                            |
|------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Test Case Design             | - Test best move fino alla vincita                                                                                                                                                                                          |
| Pre-Condition                | Il gioco klotski è stato correttamente avviato.                                                                                                                                                                             |
| Post-Condition               | Dopo l'esecuzione della mossa migliore, il gioco si trova in uno stato ottimale successivo alla mossa.                                                                                                                      |
| Test Scripts                 | - Test di esecuzione della mossa migliore in una situazione ottimale:<br>   Avviare una partita nel gioco klotski.<br>   Muovere qualche pezzo<br>   Fare clic sul pulsante "Mossa migliore".<br>   Ripetere fino a vincita |
| Test Case Execution Reports: | - Test best move fino alla vincita: ✅ Passato                                                                                                                                                                               |