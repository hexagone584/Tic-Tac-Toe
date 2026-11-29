# Tic-Tac-Toe
A simple, terminal-based interactive tic-tac-toe game that you can play against a software version of [MENACE](https://en.wikipedia.org/wiki/Matchbox_Educable_Noughts_and_Crosses_Engine).
## The Problem
When it comes to the word "AI," many people view this thing as a complicated topic, with millions of complicated lines and graphs and servers. While it can be the case for advanced AI, I wanted to showcase the origins of AI and how simple of an idea it could be.
## How It Works
![System diagram](Media/Diagram.png)

## Tech Stack
- **Languages:** Bash / Java
- **Libraries/Commands:**  
	- printf: a modern and compatible version of echo (Bash)
	- ArrayList: dynamic array useful for storing csv files (Java)
	- FileReader: java's own file I/O (Java)
	- Random: used for selecting menace's plays (Java)
- storage: .csv and .txt files to store the board and menace's game states
- APIs: N/A

## Setup
- Requires Java 17+
- Must be able to run bash scripts
	- Linux and MacOS can run fine, however for windows, you'll probably need WSL

To access the code run this:
```bash
git clone https://github.com/hexagone584/Tic-Tac-Toe
cd Tic-Tac-Toe
```

## Usage
if you want to play against menace, run this:
```bash
./start.sh main
```

if you want menace to play against a bot that does random moves or a bot that never loses, run this:
(replace `AgainstRandom` with `AgainstMiniMax`)
(if you want to do a custom positive integer amount of trials, replace `500` with your desired number)
(note: running this command will override data from previous games)
```bash
./start.sh AgainstRandom 500
```

in order to read data, run this:
(replace `AgainstRandom` with `AgainstMiniMax` or `main`)
```bash
./start.sh data AgainstRandom
```

If you want to restart menace's learning table, do this:
(replace `AgainstRandom` with `AgainstMiniMax` or `main`)
```bash
cd /AgainstRandom
../HelperClasses/Permawipe.sh y
cd ..
```

## Roadmap

- [X] Build tic-tac-toe in bash
- [X] pipe board into java to check for wins
- [X] make bot w/ reinforcement learning
- [x] collect data for the bot

### In the "Schedule" quadrant in my [Eisenhower Matrix](Media/Eisenhower%20Matrix.pdf)
- [X] make a java code that analyzes games

## Author
Jackie Yang, https://github.com/hexagone584

## AI Disclosure
[This minimax java file](AgainstMiniMax/MiniMaxBot.java) was developed by claude. it is not depended on by the rest of my hand-made java files. Its sole purpose is to be a formidible enemy that my bot can learn from, so this should count under the "dummy data" criteria