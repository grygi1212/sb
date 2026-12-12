Jak zbudowac plugin (bez instalowania czegokolwiek):
1. Zaloz konto na github.com i utworz NOWE repozytorium (np. TntCartStack).
2. Wrzuc do niego ZAWARTOSC tego folderu (pom.xml, src, .github, README) - przycisk "Add file > Upload files".
   Folder .github musi sie wgrac razem z reszta (przeciagnij caly folder).
3. Wejdz w zakladke "Actions" -> workflow "build" -> poczekaj az sie zrobi zielony.
4. Wejdz w ten przebieg i na dole pobierz artefakt "TntCartStack" (zip z TntCartStack.jar).
5. Wrzuc TntCartStack.jar do plugins/ na serwerze i zrestartuj.
