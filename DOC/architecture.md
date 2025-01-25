# Arhitektura sustava

## Pregled

Aplikacija **Library Management System** implementirana je koristeći Java programski jezik i Swing biblioteku za grafičko korisničko sučelje. Arhitektura sustava slijedi **Model-View-Controller (MVC)** obrazac dizajna.

## Komponente sustava

### 1. Model

Model predstavlja podatkovni sloj aplikacije i sadrži klase koje reprezentiraju entitete sustava:

- `User`: Apstraktna klasa koja predstavlja korisnika sustava.
- `Member`: Nasljeđuje `User`, predstavlja člana knjižnice koji može posuđivati knjige.
- `Admin`: Nasljeđuje `User`, predstavlja administratora koji ima ovlasti za upravljanje sustavom.
- `Book`: Predstavlja knjigu u knjižnici s informacijama poput statusa i dostupnih primjeraka.
- `Loan`: Predstavlja posudbu knjige od strane člana.

### 2. View

View komponenta sadrži klase odgovorne za prikaz podataka korisniku:

- `LoginFrame`: Prozor za prijavu korisnika.
- `RegistrationFrame`: Prozor za registraciju novih korisnika.
- `AdminDashboardFrame`: Administratorsko sučelje za upravljanje članovima, knjigama i posudbama.
- `MemberDashboardFrame`: Sučelje za članove s prikazom dostupnih knjiga i upravljanjem posudbama.
- `BrowseBooksPanel`: Prikazuje dostupne knjige.
- `ViewReportsPanel`: Generira izvještaje za administratore.

### 3. Controller

Controller komponenta upravlja poslovnom logikom aplikacije:

- `AuthenticationService`: Upravlja autentikacijom korisnika.
- `MemberService`: Upravljanje podacima o članovima knjižnice.
- `BookService`: Upravljanje podacima o knjigama.
- `LoanService`: Upravljanje procesom posudbe i vraćanja knjiga.

### 4. Util

Util paket sadrži pomoćne klase koje se koriste u cijeloj aplikaciji:

- `JPAUtil`: Upravljanje EntityManager instancama.
- `ExceptionHandler`: Obrada i logiranje iznimki.

## Dijagram klasa

Dijagram klasa ilustrira osnovne entitete i njihove odnose u sustavu:

![Dijagram klasa](UML_Class_Diagram.png)

## Tok podataka

1. Korisnik unosi podatke kroz View komponente (npr. `LoginFrame`).
2. View komponenta prosljeđuje podatke odgovarajućem Controller-u (npr. `AuthenticationService`).
3. Controller obrađuje podatke, komunicira s Model komponentama po potrebi.
4. Model ažurira svoje stanje prema instrukcijama Controller-a.
5. Controller obavještava View o promjenama.
6. View se ažurira i prikazuje nove podatke korisniku.

## Sigurnost

- Lozinke korisnika pohranjuju se koristeći sigurno hashiranje radi zaštite podataka.
- Pristup osjetljivim podacima ograničen je prema korisničkim ulogama (`Member` ili `Admin`).
- Implementirane su osnovne mjere za sprječavanje SQL injekcija koristeći ORM alat Hibernate.

## Skalabilnost i održavanje

- Trenutna implementacija koristi relacijsku bazu podataka (PostgreSQL) za trajnu pohranu podataka.
- Modularni dizajn omogućava lako proširenje funkcionalnosti aplikacije.
- Dodatno testiranje i optimizacija sustava omogućavaju buduće skaliranje za složenije zahtjeve.

## ERD dijagram

ERD dijagram prikazuje strukturu baze podataka, uključujući tablice `users`, `books`, `loans`, itd., s njihovim ključnim atributima i relacijama:

![ERD dijagram](ERD_Diagram.png)
