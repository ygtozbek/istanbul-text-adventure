# Istanbul Text Adventure

A text-based adventure game in Java, set in Istanbul. It is 2 AM in Taksim, the last metro is gone, and you have to find your way home to Kadıköy.

To get there you walk through Istiklal Avenue, Galata Tower, Karaköy and Galata Bridge, pick up items along the way and use them to get past the creatures blocking your path: an angry seagull, a street dog and a ticket guard.

Built as a project for CSCI 160 (Computer Science I) at North Dakota State University, Fall 2026.

## Map

```
Taksim Square ── Istiklal Avenue ── Side Street
                       │
                  Galata Tower
                       │
                    Karaköy
                       │
                 Galata Bridge  (seagull)
                       │
                    Eminönü     (street dog)
                       │
                   Ferry Pier   (ticket guard)
                       │
                     Ferry
                       │
                    Kadıköy
```

## Commands

| Command | Description |
|---------|-------------|
| `look` | Examine the room, an exit, a creature or an item |
| `get <item>` | Pick up an item |
| `use <item>` | Use an item from your inventory |
| `go <exit>` | Move through an exit |
| `inventory` | List the items you are carrying |
| `help` | Show the list of commands |

## Code structure

| Class | Role |
|-------|------|
| `Room` | A location with up to four exits, a secret exit, an item and a creature |
| `Exit` | Connects two rooms and can be blocked by a creature |
| `Item` | Something the player can pick up and use |
| `Creature` | Blocks an exit until the right item is used on it |
| `World` | Holds the starting room and the ending room |
| `TextAdventure` | Builds the Istanbul map and starts the game |
| `Game`, `Player` | Game loop and inventory, provided by the course instructor |

## Running

With NetBeans, open the project folder and press Run.

From the command line:

```bash
javac -d out src/TextAdventure/*.java
java -cp out TextAdventure.TextAdventure
```
