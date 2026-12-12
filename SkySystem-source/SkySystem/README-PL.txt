SKYSYSTEM - projekt Maven / Paper 1.21.11 / Java 21

CO JEST W PACZCE
- osobny plugin SkySystem (nie wymaga SkyPvpCore)
- komendy /apanel, /kostium, /akostium, /szaman
- panel administracyjny z kategoriami: Kostiumy, Itemy eventowe, Sety, Szaman
- podstawowe ekrany GUI i konfiguracja
- workflow GitHub Actions do budowania JAR online

WAŻNE
To jest PIERWSZA BAZOWA WERSJA projektu: zawiera szkielet paneli i nawigację.
Nie jest to jeszcze pełne odtworzenie mechanik z SkyPvpCore.jar. W szczególności
działanie eventowych przedmiotów, zapis/ekwipunek kostiumów, kreator setów,
ulepszanie i prawdziwe losowanie/aktywowanie perków szamana wymagają dalszego
zaprogramowania. Nie wrzucaj na serwer produkcyjny jako gotowego zamiennika.

JAK ZBUDOWAC JAR ONLINE PRZEZ GITHUB
1. Zaloguj sie na GitHub i utworz nowe repozytorium (np. SkySystem).
2. Rozpakuj ZIP na komputerze.
3. W repozytorium kliknij Add file -> Upload files i wgraj CALA zawartosc folderu
   SkySystem (pom.xml, src, .github, README-PL.txt). Nie wgrywaj samego folderu ZIP.
4. Kliknij Commit changes.
5. Otworz zakladke Actions.
6. Wybierz workflow "Build SkySystem". Jesli nie uruchomil sie sam, kliknij
   Run workflow.
7. Poczekaj na zielony status. Otworz zakonczone uruchomienie.
8. Na dole w sekcji Artifacts pobierz "SkySystem-JAR" i rozpakuj pobrane archiwum.
9. Plik SkySystem.jar wrzuc do plugins na serwerze Paper 1.21.11 i zrestartuj serwer.

Po pierwszym uruchomieniu plugin utworzy plugins/SkySystem/config.yml.
Do budowania wymagany jest JDK 21; GitHub Actions instaluje go automatycznie.

KOMENDY
/apanel   - panel administratora (OP)
/kostium  - szafa kostiumow
/akostium - panel administracji kostiumami (OP)
/szaman   - panel szamana

Projekt ma charakter startowy. Kolejny etap to odtworzenie mechanik z oryginalnego
JAR-a i dopracowanie GUI zgodnie z oczekiwanym wygladem.
