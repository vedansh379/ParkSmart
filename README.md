# ParkSmart — Mall Parking Occupancy System

ParkSmart is a Java console application that simulates a mall parking lot with 10 numbered spaces. An attendant can register arriving vehicles, remove departing vehicles, view every slot, and check the current occupancy summary.

## Features

- Park a vehicle in the first available slot (first-fit allocation).
- Prevent duplicate vehicle registrations.
- Remove a vehicle using its vehicle number.
- Display all parking slots and their status.
- Display occupied spaces, free spaces, and occupancy percentage.
- Validate vehicle numbers (letters and digits only; no spaces).

## Technology and DSA concepts

- **Language:** Java (JDK 11 or newer)
- **Interface:** Console / command line
- **Data structure:** Array (`String[]`)
- **Algorithms:** Linear search and sequential first-fit traversal
- **Other concepts:** Array traversal, counters, input validation

## Project structure

```text
ParkSmart/
├── src/
│   ├── Main.java
│   └── ParkingLot.java
├── bin/
│   ├── Main.class
│   └── ParkingLot.class
├── doc/
│   ├── Abstract.md
│   └── Review.md
├── .gitignore
├── README.md
└── Run.bat
```

All Java source files are in `src/`, compiled class files are in `bin/`, and project documentation is in `doc/`.

## How to run

### Windows

Install JDK 11 or newer, open the project folder, and double-click `Run.bat`.

### Terminal (Windows, macOS, or Linux)

Run these commands from the project root:

```bash
javac --release 11 -d bin src/Main.java src/ParkingLot.java
java -cp bin Main
```

## Menu options

| Option | Action |
|---|---|
| 1 | Park a vehicle |
| 2 | Remove a vehicle |
| 3 | Show all parking slots |
| 4 | Quit |

Each run starts with an empty parking lot. The current version stores data in memory only; vehicle records are not retained after the program closes.

## DSA complexity

Let `n` be the number of parking spaces.

| Operation | Time complexity | Reason |
|---|---:|---|
| Find a vehicle | O(n) | Linear search through the array |
| Park a vehicle | O(n) | Duplicate check and first-free-slot scan |
| Remove a vehicle | O(n) | Search for the vehicle |
| Show all slots | O(n) | Traverses every array element |
| Show summary | O(1) | Uses the maintained occupied counter |
| Storage | O(n) | One array element per parking space |

## GitHub submission checklist

1. Create a GitHub repository and push this complete project folder.
2. Add every team member under **Settings → Collaborators** and ask them to accept the invitation.
3. Each contributor must make at least **four genuine commits from their own GitHub account**. Coordinate separate meaningful tasks; do not create misleading or backdated commits.
4. Verify the Contributors page / commit history shows each member's contributions.
5. Share the repository URL for the review.

See `doc/Abstract.md` for the abstract and `doc/Review.md` for the architecture flow, demo sequence, and viva questions.
