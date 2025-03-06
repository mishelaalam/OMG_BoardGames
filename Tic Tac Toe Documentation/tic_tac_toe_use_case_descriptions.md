# Use Case: Undo a Move In Tic Tac Toe

### Iteration: 1

### Primary Actor: Player

### Goal in Context: The player wants to redo their move from a possible mistake.

### Preconditions:
- The player is currently in an active game.
- A move has been made
- The undo feature is enabled (if applicable)

### Trigger: 
- The user selects from the setting interface “undo” during their turn.

### Scenario:
1. The player clicks the "Undo" button.
2. The system verifies that there is a previous move to undo.
3. The system removes the most recent move from the board.
4. The turn reverts to the previous player.
5. The system updates the board to reflect the undone move.
6. The game continues

### Post conditions:
1. The last move is removed from the board.
2. The game state is updated, reverting to the previous player's turn.

### Exceptions:
1. Multiplayer Mode Exception:
    - If playing online against another player, the system needs both players to agree before undoing a move.

### Priority: 
- Medium: Enhances the player experience but is not a core requirement for the game to proceed as normal.

### When Available: 
- During the game before the game concludes to a win, loose or draw

### Frequency of Use: 
- When a player makes an unattended move

### Channel to Actor: 
- GUI, Application interface. With the undo

### Secondary Actors:
- None

### Channel to Secondary Actors: 
- None

### Open Issues: 
- None.


---


# Use Case: Finding a Match Online

### Iteration: 1

### Primary Actor: User (Player)

### Goal in Context: The player wants to play with a online player.

### Preconditions:
- The user is logged into the game.
- The user has an active internet connection.
- The game server is running and matchmaking is available.

### Trigger: 
- The user selects from the menu interface “Join a Match”.

### Scenario:
1. The player selects from the menu interface, “Join a Match”
2. The system connects to the game server and searches for an available opponent.
3. The system pairs the players and load the game
4. The system assigns X and O to each palyer
5. Players make a move.
6. The game continues until the match finishes.

### Post conditions:
1. The user is successfully paired with an opponent

### Exceptions:
1. No Opponent Found:
 - The system displays a message: "No players available. Please try again later."
2. Connection Lost:
 - If the player disconnects before the match starts, they return to the main menu.
 - If the opponent disconnects mid-game, the system may declare the player in the game winner or replaces the opponenet with AI

### Priority: 
- High: Essential for online gameplay.

### When Available: 
- Anytime the player would like to play in this mode and has a valid connection

### Frequency of Use: 
- Once before the player starts a game

### Channel to Actor: 
- GUI, Application interface. With the “Find a Match” button

### Secondary Actors:
- Game Server

### Channel to Secondary Actors: 
- Matchmaking System

### Open Issues: 
- Should this feature include a choice to match players by skills or location for better connectivity.


---


# Use Case: Playing Against Ai

### Iteration: 1

### Primary Actor: User (Player)

### Goal in Context: The player wants to play solo mode, with an ai.

### Preconditions:
- The player is in the tic tac toe game.
- Ai option is available

### Trigger: 
- The user selects from the menu interface “Play vs AI”.

### Scenario:
1. The player selects from the menu interface, “Play vs AI”
2. The system gives an option of level selection 
 - Easy
 - Medium
 - Hard
3. The player selects a level
4. The game begins
5. The system makes a move depending on level of difficulty.
6. The game continues until the match finishes.

### Post conditions:
1. The user is successfully paired with an opponent

### Exceptions:
1. AI lags:
 - The system crashes
### Priority: 
- High: Essential for single-player gameplay.

### When Available: 
- Before the player starts a game

### Frequency of Use: 
- Once before the player starts a game

### Channel to Actor: 
- GUI, Application interface. With the “Play vs Ai” button

### Secondary Actors:
- None

### Channel to Secondary Actors: 
- None

### Open Issues: 
- None


---


# Use Case: Restaring the Game

### Iteration: 1

### Primary Actor: User (Player)

### Goal in Context: The player wants to start another game after finishing the previous game.

### Preconditions:
- The player is in the tic tac toe game.
- The restart option is available

### Trigger: 
- The user selects from the menu interface “Restart Game”.

### Scenario:
1. The player selects from the menu interface, “Restart Game”
2. The system gives a confirmation to restart the game
3. The player selects their inteded action
4. The game restarts again and prompts the player to select game mode.

### Post conditions:
1. The game resets.

### Exceptions:
1. System failure:
 - The system crashes

### Priority: 
- High: Essential for gameplay.

### When Available: 
- During the game

### Frequency of Use: 
- Anytime after player starts a game

### Channel to Actor: 
- GUI, Application interface. With the “Restart Game” button

### Secondary Actors:
- None

### Channel to Secondary Actors: 
- None

### Open Issues: 
- None


---

# Use Case: Make a move 

### Iteration: 1

### Primary Actor: Player 

### Goal in Context: The player wants to play a play which is either O or X

### Preconditions:
- It is the player’s turn.
- he selected cell is empty.

### Trigger: 
- The player clicks on an empty cell.

### Scenario:
1. he player selects an empty cell.
2. The system places the player's mark (X or O) in the selected cell.
3. The system checks if the move results in a win or draw.
4. If the game is not over, the turn switches to the next player.


### Post conditions:
1. The board updates with the player’s mark.
2. The game progresses to the next turn.

### Exceptions:
1. If the selected cell is already occupied, the system displays an error message.

### Priority: 
- High – Essential for gameplay.

### When Available: 
- During an active game.

### Frequency of Use: 
- Multiple times per game.

### Channel to Actor: 
- GUI, Application interface. With the undo

### Secondary Actors:
- None

### Channel to Secondary Actors: 
- None

### Open Issues: 
- None.




# Use Case: Start a new game 

### Iteration: 1

### Primary Actor: Player 

### Goal in Context: The player wants to start a new Tic-Tac-Toe match.

### Preconditions:
- The game is launched.
- No game is currently in progress.

### Trigger: 
- The player selects the "New Game" option.

### Scenario:
1. The player selects "New Game."
2. The system initializes a new empty 3x3 board.
3. The system randomly chooses which player will go first.
4. The game begins with the first player making a move.


### Post conditions:
1. A new game board is displayed.
2. Players can start making moves.

### Exceptions:
1. If game is already running can't find another game.

### Priority: 
- High – Essential for gameplay.

### When Available: 
- Every time a new match is started.

### Frequency of Use: 
- Whenever new game is found.

### Channel to Actor: 
- GUI, Application interface. With the undo

### Secondary Actors:
- None

### Channel to Secondary Actors: 
- None

### Open Issues: 
- None.





# Use Case: Check for a Win 

### Iteration: 1

### Primary Actor: System

### Goal in Context: The system checks if a player has won the game.

### Preconditions:
- After a has been move has been made.

### Trigger: 
- The system automatically checks for a winning condition after every move.

### Scenario:
1. The system checks if the current player's marks form a winning pattern.
2. If a win is detected, the system announces the winner.
3. The game ends.


### Post conditions:
1. If a player has won, the system displays the winner and stops further moves.

### Exceptions:
1. None

### Priority: 
- High – Essential for determining the game outcome.

### When Available: 
- After every move

### Frequency of Use: 
- Multiple times per game

### Channel to Actor: 
- System-generated check.

### Secondary Actors:
- None

### Channel to Secondary Actors: 
- None

### Open Issues: 
- None.

---


## Use Case: Pause the Game

**Iteration:** 1  
**Primary Actor:** Player  
**Goal in Context:** The player wants to pause the current game.  

### Preconditions:
- The game is ongoing.
- The player is actively engaged in the game.

### Trigger:
- The player selects the "Pause" button during the game.

### Scenario:
1. The player selects the "Pause" button.  
2. The system pauses the game and displays a pause menu.  
3. The player has the option to either resume the game, restart the game, or exit to the main menu.  
4. The system waits for the player's decision.

### Post Conditions:
- The game is paused.  
- The game state is saved, and the player can resume the game from the same point.

### Exceptions:
- If the system crashes while paused, the game may need to be restarted.  

### Priority:
- Medium – Enhances user experience but doesn't affect core gameplay.

### When Available:
- Anytime during active gameplay.

### Frequency of Use:
- Infrequent, only when the player needs a break.

### Channel to Actor:
- GUI, Application interface with the "Pause" button.

### Secondary Actors:
- None.

### Channel to Secondary Actors:
- None.

### Open Issues:
- None.

---

## Use Case: Display Game Draw

**Iteration:** 1  
**Primary Actor:** System  
**Goal in Context:** The system detects when the game ends in a draw.

### Preconditions:
- A game has ended without a winner.

### Trigger:
- The system determines that no player has won, and all cells are filled.

### Scenario:
1. The system detects that there are no remaining empty cells on the board.  
2. The system checks if there is a winner.  
3. If no winner is found, the system announces a draw.  
4. The game ends, and the player can opt to start a new game.

### Post Conditions:
- A draw message is displayed, and the game ends.

### Exceptions:
- None.

### Priority:
- High – Necessary for determining game results.

### When Available:
- After all cells are filled without a winner.

### Frequency of Use:
- Infrequent, only when no one wins.

### Channel to Actor:
- System-generated message.

### Secondary Actors:
- None.

### Channel to Secondary Actors:
- None.

### Open Issues:
- None.

---

## Use Case: Switch Player Turn

**Iteration:** 1  
**Primary Actor:** System  
**Goal in Context:** The system alternates turns between two players.  

### Preconditions:
- A game is in progress.
- The players are alternating between X and O.

### Trigger:
- The system automatically switches turns after each valid move.

### Scenario:
1. The system checks for a valid move after each player's turn.  
2. Once a valid move is made, the system switches to the other player.  
3. The new player's turn begins.

### Post Conditions:
- The current player's turn ends, and the new player is set to take their turn.

### Exceptions:
- If the current player tries to make a move out of turn, the system displays an error.

### Priority:
- High – Essential for gameplay.

### When Available:
- After each move.

### Frequency of Use:
- Every turn.

### Channel to Actor:
- System-generated, automatically changing player turn.

### Secondary Actors:
- None.

### Channel to Secondary Actors:
- None.

### Open Issues:
- None.


---

# Use Case: Change Board Size
**Iteration:** 1

**Primary Actor:** Player

**Goal in Context:** The player wants to change the size of the board to play with a different grid dimension (e.g., 3x3, 4x4, 5x5), adding variety and customization to the game.

## Preconditions:
- The player is in the game settings menu or the main menu.
- The option to change the board size is available.
- No active game session is in progress, or the player has the option to restart the game with the new size.

## Trigger:
- The player selects the "Change Board Size" option from the settings menu.

## Scenario:
1. The player navigates to the settings menu from the main menu.
2. The player selects the "Change Board Size" option.
3. The system displays a list of available board sizes (e.g., 3x3, 4x4, 5x5).
4. The player selects the desired board size.
5. The system updates the game settings with the selected board size.
6. If no game is in progress, the player is immediately prompted to start a new game with the selected board size.
7. If a game is already in progress, the system asks the player if they want to restart the game with the new size, confirming the choice before proceeding.
8. The system restarts the game with the new board size (if applicable).

## Postconditions:
- The game board is updated to the chosen size.
- A new game starts with the selected board dimensions (if a game was not in progress).
- If a game was in progress, it is either restarted with the new board size or resumed as previously chosen by the player.

## Exceptions:
- **Game in Progress:** If a game is already in progress, the system prompts the player with a confirmation dialog to either restart the game with the new board size or cancel the operation.
- **Unsupported Size:** If the selected board size is unsupported (e.g., exceeding the maximum size allowed), the system displays an error message: "Invalid board size. Please select a valid option."

## Priority:
- Medium – Enhances gameplay experience and offers players more variety, but is not critical to the basic functionality of the game.

## When Available:
- Before starting a new game or while accessing the settings menu.

## Frequency of Use:
- Occasionally, typically when the player seeks a different or more challenging game experience.

## Channel to Actor:
- GUI, Application interface where the "Change Board Size" option is clearly visible and accessible.

## Secondary Actors:
- None

## Channel to Secondary Actors:
- None

## Open Issues:
- **Custom Dimensions:** Should there be an option to allow players to fully customize board dimensions beyond preset sizes (e.g., 6x6, 7x7)?
- **Win Condition:** Should the win condition adapt based on the size of the board? For example, would a 4x4 grid require "4 in a row" to win, as opposed to the standard "3 in a row"?


---


# Use Case: Forfeit a Game

### Iteration: 1

### Primary Actor: Player

### Goal in Context: The player wants to end the game

### Preconditions:
- The player is currently in an active game.
- forfeit is enabled

### Trigger: 
- The user selects from the setting interface “Forfeit”

### Scenario:
1. The player clicks the "Forfeit" button.
2. The system verifies that players decision.
3. if the player agrees, game ends

### Post conditions:
1. Game Ends immediately
2. opponenet is declared winner

### Exceptions:
1. Multiplayer Mode Exception:
    - If playing online against another player, the system notifys other player they have won

### Priority: 
- Medium: Enhances the player experience but is not a core requirement for the game to proceed as normal.

### When Available: 
- During the game before the game concludes to a win, loose or draw

### Frequency of Use: 
- When a player makes an unattended move

### Channel to Actor: 
- GUI, Application interface. With the undo

### Secondary Actors:
- None

### Channel to Secondary Actors: 
- None

### Open Issues: 
- Should a forfeit be recorded as a loose.


---


# Use Case: Select a Game Mode

### Iteration: 1

### Primary Actor: Player

### Goal in Context: The player wants to select a game mode before starting gameplay.

### Preconditions:
- The player has launched the game.
- The main menu or game mode selection screen is accessible.
- Different game modes (AI, local multiplayer, online multiplayer) are available.

### Trigger: 
- The player selects the "Game Mode" option from the main menu.

### Scenario:
1. The player navigates to the game mode selection screen.
2. The system displays available game modes:
  - Single Player (vs AI)
  - Local Multiplayer (vs another player on the same device)
  - Online Multiplayer (vs another player over the internet)
3. The player selects a game mode.
4. The system verifies the selection:
  - If Single Player, the system prompts the player to select an AI difficulty level.
  - If Local Multiplayer, the system confirms the second player is ready.
  - If Online Multiplayer, the system attempts to connect to an opponent or a matchmaking service.
5. The system initializes the game based on the selected mode.
6. The game begins with the selected mode settings.

### Post conditions:
1. The selected game mode is set.
2. The game is initialized and ready for play.
3. If online multiplayer, the system connects the player to an opponent or a lobby.

### Exceptions:
1. Connection Error (Online Mode Exception):

If the player selects online multiplayer but there is no internet connection or the matchmaking service fails, the system notifies the player and provides options to retry or select another mode.
2. Player Cancellation:

If the player decides to return to the main menu before finalizing the mode selection, the game cancels the mode selection and returns to the previous screen.

### Priority: 
- High – Essential for starting the game, as mode selection defines how gameplay proceeds.

### When Available: 
- Before the game starts, during the mode selection phase.

### Frequency of Use: 
- Once per game session before gameplay begins.

### Channel to Actor: 
- GUI, Application interface.

### Secondary Actors:
- Opponent (for multiplayer modes): In online multiplayer, the opponent must be available for the game to proceed.

### Channel to Secondary Actors: 
- Game server (for online multiplayer matchmaking).

### Open Issues: 
- Should the game allow switching game modes mid-session?
- If a player disconnects in online multiplayer, what happens?

---



# Use Case: Resume Game

### Iteration: 1

### Primary Actor: Player

### Goal in Context: The player wants to end the game

### Preconditions:
- The game is currently paused.
The player has access to the "Resume" option in the pause menu.
The game state has been saved in memory.

### Trigger: 
- The player selects the "Resume" option from the pause menu.

### Scenario:
1. The player accesses the pause menu.
2. The system displays available options, including "Resume Game."
3. The player selects "Resume Game."
4. The system restores the saved game state.
5. All in-game actions (e.g., movement, timers, AI behavior) resume from where they were paused.
6. The pause menu disappears, and the player regains control.

### Post conditions:
1. The game resumes from the exact point it was paused.
2. The player regains full control of the game.
3. Timers, animations, and interactions resume without data loss.

### Exceptions:
1. Online Multiplayer Exception:

  - If the player resumes a paused online match, the system verifies if the connection is still active.
  - If the opponent disconnected during the pause, the game may attempt to reconnect or declare a forfeit.
2. Corrupted Game State Exception:

  - If an error occurs while restoring the game state, the system may reload from the last valid checkpoint (if applicable).

### Priority: 
- High – Essential for smooth gameplay and user experience.

### When Available: 
- Anytime the game is paused.

### Frequency of Use: 
- Whenever the player resumes after pausing.

### Channel to Actor: 
- GUI, Application interface. 

### Secondary Actors:
- Opponent (for online multiplayer): If applicable, the opponent must wait for the player to resume.

### Channel to Secondary Actors: 
- Game server (for online multiplayer, if pausing is supported).

### Open Issues: 
- Should there be a countdown before resuming in multiplayer to ensure fairness?
- Should resuming automatically trigger an autosave in single-player mode?