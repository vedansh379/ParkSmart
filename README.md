# ParkSmart | Mall Parking Occupancy

## Run the project

Install a JDK version 11 or newer. On Windows, extract the ZIP and double-click Run.bat.
Alternatively, open a terminal in ParkSmart and run these commands.

    javac --release 11 -d bin src/Main.java src/ParkingLot.java
    java -cp bin Main

Use 1 for entry, 2 for departure, 3 for the slot list and 4 to quit.
Enter vehicle numbers without spaces. The summary refreshes after each action.
Each run starts empty. To change capacity, replace 10 in new ParkingLot(10)
in src/Main.java with another positive integer and recompile.

## Project files

- src/Main.java handles the menu and keyboard input.
- src/ParkingLot.java manages the array, searches and occupancy count.
- bin/ contains the compiled classes.
- doc/Abstract.md describes the project.
- doc/Review.md contains the flow, demo and questions for the review.

## Team submission

One teammate can create a GitHub repository, upload the project and invite
everyone under Settings > Collaborators. Check that everyone accepts.
Each member needs at least four genuine commits under their own account.
For example, a member adding a vehicle search option could commit the lookup
method, menu integration, tests and updated instructions separately.
Check the contribution history before submitting the repository link.
