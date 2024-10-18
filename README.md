# Navigation Project

## Description
Dieses Projekt untersucht und vergleicht verschiedene Suchalgorithmen, wie Depth-First Search, Breadth-First Search, Best-First Search und A*. Ziel ist es, die Effizienz und Performance der Algorithmen zu messen und zu optimieren. Die zugehörigen Daten bestehen aus Edges und Nodes aus Schweizer Orten, die in CSV-Dateien hinzugefügt wurden. Die Algorithmen nutzen diese Daten, um den "besten/kürzesten" Weg zu finden.

## Project Structure
- **CSV Files**:
    - **ZNodes.csv**: Enthält die Informationen über die Knoten, inklusive der Koordinaten.
    - **ZEdges.csv**: Enthält die Informationen über die Kanten, d.h. Verbindungen zwischen den Knoten und deren Distanzen.
- **Search Algorithms**:
    - **DepthFirst.java**: Implementierung des Tiefensuchalgorithmus.
    - **BreadthFirst.java**: Implementierung des Breitensuchalgorithmus.
    - **BestFirst.java**: Implementierung des Best-First-Algorithmus, welcher heuristische Informationen zur Wegfindung verwendet.
    - **AStar.java**: Implementierung des A*-Algorithmus, der sowohl heuristische als auch Pfadlängenkosten berücksichtigt, um effizientere Wege zu finden.
    - **BeamSearch.java**: Implementierung des Beam-Search-Algorithmus, der eine begrenzte Anzahl von Pfaden gleichzeitig verfolgt, um die Suchbreite zu kontrollieren.
- **MapData.java**: Diese Klasse liest die Knoten- und Kanteninformationen aus den CSV-Dateien und stellt die erforderlichen Datenstrukturen (z.B. Adjazenzlisten) für die Algorithmen bereit.
- **Zeitmessung**: Bei jedem Algorithmus wird die Ausführungszeit gemessen, um deren Effizienz zu vergleichen.

## Getting Started
### Prerequisites
- **Java**: Alle Algorithmen und Hilfsklassen sind in Java implementiert. Stellen Sie sicher, dass eine aktuelle JDK-Version installiert ist.
- **IntelliJ IDEA**: Wir empfehlen die Nutzung dieser IDE zur Entwicklung und zum Debuggen des Codes.

### Installation
1. **Repository klonen**:
   git clone https://gitlab.fhnw.ch/philipp.dunkel/navigationproject.git
2. **CSV-Dateien vorbereiten**: Stellen Sie sicher, dass die CSV-Dateien (`ZNodes.csv`, `ZEdges.csv`) im Ordner `src/main/java/MapData` vorhanden sind.

## Usage
1. **Projekt öffnen**: Öffnen Sie das Projekt in IntelliJ IDEA.
2. **Algorithmen ausführen**: Jeder Algorithmus kann durch die entsprechende Klasse (z.B. `DepthFirst`, `BreadthFirst`) in der IDE gestartet werden. Die Start- und Zielknoten können in der jeweiligen `main`-Methode angepasst werden.
3. **Ergebnisse vergleichen**: Nach der Ausführung wird die benötigte Zeit für die Pfadsuche in der Konsole ausgegeben. Die Ergebnisse können verwendet werden, um die Leistung der Algorithmen zu vergleichen und zu analysieren.

## Collaborate with your team
- **Branches**: Für neue Features oder Änderungen erstellt jeder Entwickler einen neuen Branch.
- **Pull Requests**: Bevor Änderungen in den Hauptbranch gemergt werden, muss ein Pull Request erstellt werden, der von mindestens einem Teammitglied geprüft wird.
- **Commit-Richtlinien**: Jede Änderung sollte in einem eigenen Commit dokumentiert werden, mit aussagekräftigen Nachrichten, die die vorgenommenen Änderungen erklären.

## Roadmap
- **Optimierung der Algorithmen**: Nach der Implementierung werden die Algorithmen optimiert, indem Datenstrukturen verbessert und Heuristiken verfeinert werden.
- **Parallelisierung**: Untersuchung, ob die Algorithmen durch Parallelisierung verbessert werden können, insbesondere bei sehr grossen Graphen.

## Project Status
Das Projekt ist aktiv in Entwicklung. Weitere Verbesserungen und Optimierungen sind geplant, um die Performance der Algorithmen zu steigern und neue Funktionen hinzuzufügen.

