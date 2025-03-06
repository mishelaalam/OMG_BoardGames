# Checkers Game Logic – Iteration 1 Planning Document

**Deadline**: 2025/03/05

## This Document

The purpose of this document is to organize and plan any details needed for the construction and implementation of Checkers. Any information not traditionally stored in other documentation conventions will be stored here, such as game rules.

# Milestones & Task Breakdown

1. Extract and document the detailed Checkers game rules
2. Use Case Descriptions & Diagrams
    1. Start Game (Board setup)
    2. Move Piece
    3. Capture
    4. Piece Kinging
    5. Game Termination
    6. Forfeiting
    7. New player to checkers (rules?)
    8. Save game
    9. Loading a saved game
    10. Exit Game
    11. Exit Checkers
    12. Settings
3. Class Diagram
    1. Checkers(Game)
    2. Board
    3. Piece
    4. Move
    5. Player

# **Setup**

An 8x8 grid red and black (or any 2 colours) board with 12 checker pieces set on each player's black tiles of the first 3 rows.

# **Rules**

In checkers, players take turns moving their checkers diagonally on dark squares. The goal is to reach the opponent's side of the board.

## Movement

- Checkers can only move forward at the beginning of the game.
- Checkers can move one space at a time unless they jump.
- Checkers can move up and down when they become kings.
- Kings can move in any direction.

## Jumping

- A checker can jump over an opponent's checker if the square beyond the opponent's checker is empty.
- A checker can jump forward or backward diagonally.
- If a jump puts a checker in a position to jump another opponent's checker, a double jump can be made.

## Capturing

- A player must capture an opponent's checker if the opponent's checker occupies the next square and there isn't another checker on the next square.

## Kinging

- When a piece reaches the row on the opponent’s side- king row, it is promoted to King.
- King is allowed to move both forward and backward.

## Winning

- A player wins by either capturing all of their opponent's pieces or by blocking them into positions such that their opponent is unable to make a move.

# To Do

- Split the use case description into 3 and complete them by Monday.

  - Done

- Complete the Structure diagram together.

  - Done

- Complete Use Case Diagram together

  - Done

# Deadline

Wednesday 11:59pm