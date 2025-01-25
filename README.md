# Library Management System

## 📖 Opis problema

Projekt "Library Management System" razvijen je kao rješenje za upravljanje knjižnicom, omogućujući korisnicima (članovima i administratorima) jednostavno upravljanje knjigama, članovima i posudbama.

### Glavne funkcionalnosti uključuju:
- **Registracija i autentikacija korisnika** (članova i administratora).
- **Upravljanje knjigama** (dodavanje, ažuriranje, brisanje).
- **Posudbe i praćenje statusa knjiga**.
- **Generiranje izvještaja** o posudbama i dostupnosti knjiga.

---

## 📂 Struktura projekta

Projekt je razvijen koristeći **MVC arhitekturu**, koja jasno odvaja odgovornosti između logike prezentacije (View), poslovne logike (Controller) i sloja podataka (Model).

## 🛠️ Korišteni principi dizajna

### MVC (Model-View-Controller)

### Ostali korišteni obrasci dizajna
- **Repository Pattern**: Apstraktira sloj pristupa podacima radi bolje modularnosti.
- **Dependency Injection**: Omogućuje fleksibilnost i jednostavnije testiranje.
- **Strategy Pattern**: Koristi se za implementaciju dinamičkog filtriranja knjiga.
- **Facade Pattern**: Koristi se za pojednostavljenje autentikacije korisnika.

---

## 🧰 Korištene biblioteke i alati

- **PostgreSQL**: Relacijska baza podataka za pohranu podataka o korisnicima, knjigama i posudbama.
- **Jakarta Persistence API (JPA)**: Upravljanje perzistencijom podataka.
- **Hibernate**: ORM za mapiranje klasa na relacijske tablice.
- **JUnit & Mockito**: Jedinično testiranje i mockiranje.
- **Logback**: Logging za praćenje rada aplikacije.

### Popis korištenih vanjskih ovisnosti:
| Biblioteka         | Verzija  | Opis i dokumentacija |
|--------------------|----------|----------------------|
| `postgresql`      | 42.7.1   | [PostgreSQL JDBC Driver](https://jdbc.postgresql.org/) |
| `hibernate-core`  | 6.2.7    | [Hibernate ORM](https://hibernate.org/orm/) |
| `jakarta.persistence-api` | 3.1.0 | [Jakarta Persistence API](https://jakarta.ee/specifications/persistence/) |
| `logback-classic` | 1.4.14   | [Logback Documentation](https://logback.qos.ch/) |
| `junit-jupiter`   | 5.10.1   | [JUnit Documentation](https://junit.org/junit5/) |
| `mockito-core`    | 5.10.0   | [Mockito Documentation](https://site.mockito.org/) |

---

## 💾 Instalacija i pokretanje

### Preduvjeti
- Java 19
- Maven
- PostgreSQL baza podataka

### Koraci za pokretanje
1. Klonirajte repozitorij:
   ```bash
   git clone https://github.com/mgales22/library-management.git
   ```
2. Uredite datoteku `persistence.xml` s podacima za pristup vašoj bazi podataka.
3. Pokrenite aplikaciju koristeći Maven:
   ```bash
   mvn clean install
   mvn exec:java
   ```

4. Admin korištenje aplikacije
- Admin račun se samostalno unosi u bazu podataka, ideja je da se samo članovi mogu registrirati.
---


## 🤝 Autor

- **Autor**: [Marin Galešić]
- **Studij**: [Informacijske tehnologije - Sveučilište u Zadru]

---

