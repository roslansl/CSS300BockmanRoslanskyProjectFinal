# Monster Battle Arena

Monster Battle Arena is a Java console game created for CSS 300: Programming 2 Java at Concordia University, Saint Paul. Build a team of mages and warriors, battle randomly generated opponents, and save or load your team.

## Features

- View, add, and remove team members
- Create warriors with defense or mages with magic power
- Battle randomly generated warrior and mage opponents in turn-based combat
- Save your team to a text file and load it later
- Validate character stats when creating a character

## Requirements

- Java Development Kit (JDK) installed and available on your `PATH`

## Build and run

From the repository root, compile the Java source files and start the game:

```shell
javac -d out src/*.java
java -cp out Main
```

You can also open the project in IntelliJ IDEA and run the `Main` class.

Run the game from the repository root so it can find `Characters.txt` when loading or saving the team.

## Menu

| Option | Action |
| --- | --- |
| 1 | View team |
| 2 | Add character |
| 3 | Battle opponent |
| 4 | Save team |
| 5 | Load team |
| 6 | Remove character |
| 7 | Quit |

New characters can be a `MAGE` or `WARRIOR`. Health and attack power must be from 1 to 100. A mage's mana or a warrior's defense must be from 1 to 20. When selecting a team member to battle or remove, enter the number displayed next to their name; the list starts at 0.

## Team save file

The game reads and writes `Characters.txt` in the current working directory. Each line contains a character's type, name, health, attack power, and special stat, separated by pipe characters:

```text
Mage|John|50|10|5
Warrior|Aragorn|90|16|12
```

Saving replaces the file's contents with the current team. Loading adds the file's characters to the current team.

## Authors

Logan Bockman and Lauren Roslansky
