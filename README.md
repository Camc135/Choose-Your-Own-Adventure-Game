# Choose-Your-Own-Adventure-Game

This project is a choose your own adventure game that poses questions to the user about which actions they can take, and based of user choices, creates different story lines.

## The Problem

I am trying to create a project/game that a user, or multiple users, can quickly play in the terminal, without any prior knowledge or experience.

## How It Works

This software uses Java to create a multi-path program. The program starts by printing out context to the story and asking the user to choose action 1 or action 2. Each action the user takes brings the user to a different question and path. The program continues this way for multiple questions, and then ends, allowing the user to see the conclusion to their specifically chosen path. The user then has the option to quit the program or to restart the game.

<img width="583" height="799" alt="CS 193 Final Project System Diagram drawio" src="https://github.com/user-attachments/assets/77724c60-fc1c-426b-a7d1-1dea957b91d6" />

## Tech Stack

- **Language:** Bash / Java 
- **Libraries:** Scanner

## Setup

```bash
git clone https://github.com/Camc135/Choose-Your-Own-Adventure-Game
cd Choose-Your-Own-Adventure-Game
cd src
java Game.java
```
Project Running Example:
<img width="857" height="297" alt="193 Final Project Running Example" src="https://github.com/user-attachments/assets/4e8158ea-2705-42c1-bba6-a60dba72033c" />
1 and 2 are valid user inputs, all other inputs are rejected. Outputs depend on the part of the story, but are different story lines depending on user input.

## Demo
[Video Walk Through](https://youtu.be/p5wtLSkXvZk)

## Roadmap

- [x] Create two paths for the user for each question
- [x] Add 1 more question and 2 possible paths
- [x] Allow the user to play again or quit program
- [ ] Add another question to each original path, leading to 8 possible endings
- [ ] Allow users to back up one step
- [ ] Make game multiplayer

## Author

Campbell McWherter, https://github.com/Camc135
