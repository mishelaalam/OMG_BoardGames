# **Use Case Descriptions - Checkers**

### **Documented Use Case Descriptions:**

1. Start Game
2. Move Piece
3. Display Possible Moves
4. Capture
5. Piece Kinging
6. Game Termination
7. Forfeiting
8. Display Score
9. Tutorial mode
10. Save game
11. Loading a saved game
12. Exit Game
13. Exit Checkers
14. Settings

### Use Case: Piece Kinging

**Iteration:** 2

**Primary Actor:** Player

**Goal in context:** To promote a piece that has reached the opposite end of the checkerboard to king.

**Preconditions:**

1. A game is in progress.

**Trigger:** The last move of the game concluded with a regular piece reaching the opposing side’s ‘king row’.

**Scenario:**

1. A player’s turn begins.
2. The player moves one of their pieces, with its final position being at the king row of the opposing side of the board.
3. The piece is automatically promoted to the rank of ‘King’; portrayed via the piece’s on-screen avatar changing.
4. The ‘King’ piece is now permitted to move both forwards and backwards diagonally, rather than being restricted to the former.

**Post conditions:**

1. The newly kinged piece is now permitted to move with all capabilities corresponding to its rank (diagonally forwards and backwards).

**Exceptions**: N/A

**Priority:** Moderate

**When available:** Within 2nd iteration

**Frequency of use:** Moderately infrequent

**Channel to actor:** Visual feedback to players via the promoted piece’s avatar changing.

**Secondary Actors:** N/A

**Channel to secondary actors:** N/A

**Open Issues:** N/A

### Use case: Start Game

**Iteration**: 1

**Primary Actor**: Player

**Goal in context**: To start a new game session by setting up board and pieces

**Preconditions: Players have started a new game**

**Trigger**: The player selects “Start Game” Button

**Scenario**:

1. The system receives new game command from player
2. The system creates a new board with an 8\*8 grid
3. Initializing board by placing 12 pieces

**Post conditions:**

1. The board is fully initialized with all pieces in correct positions

**Exceptions**:

1. Fail to initialize, error message displayed
2. Player data missing

**Priority**: High

**When available**: At the start of any new game

**Frequency of use**: Every time a new game is started

**Channel to actor**: GUI

**Secondary actors**: N/A

**Channel to secondary actors**:N/A

**Open issues**: N/A

### Use Case: Save game

**Iteration:** 2

**Primary Actor:** Player

**Goal in context:** A player wishes to store the state of the checkers game for another time.

**Preconditions:**

1. The game is in progress and has changed since its initial state.

**Trigger:** The player selects the “save” option.

**Scenario:**

1. The player accesses the in-game menu.
2. The player selects the “Save Game” option.
3. The system prompts the player to confirm the save action.
4. Upon confirmation, the system captures the current state of the checkers game, including piece positions, player turns, and any relevant metadata.
5. The system writes the game state to a file or designated storage location.
6. A success message is displayed to the player, confirming the game has been saved.
7. The secondary player (if applicable) also receives a notification that the game has been saved.
8. The player can choose to exit the menu and continue playing or leave the game, knowing it can be resumed later.

**Post conditions:**

1. The current game is encrypted and stored locally on a .txt file.

**Exceptions**:

1. Local disk space exceeded: error message displays
2. Game is still in original state: error message displays

**Priority:** Moderate

**When available:** Within 3rd iteration

**Frequency of use:** Moderately infrequent

**Channel to actor:** Visual feedback notifying player of successful file save.

**Secondary Actors:** The other player of the set game.

**Channel to secondary actors:** Visual feedback notifying player of successful file save.

**Open Issues:** Should the game automatically save in case of a crash? If only one player initiates “Save Game,” does the other player's game save on their device automatically? How much disk space should be used per save?

### Use Case: Load game

**Iteration:** 2

**Primary Actor:** Player

**Goal in context:** A player wishes to load the state of the checkers game from another time.

**Preconditions:**

1. The game is in progress and has changed since its initial state.
2. The game state has been saved previously using Save Game

**Trigger:** The player selects the “load” option.

**Scenario:**

1. The player accesses the in-game menu.
2. The player selects the “Load Game” option.
3. The system presents a list of previously saved game states.
4. The player selects the desired saved game from the list.
5. Upon successful verification, the system loads the saved game state, restoring piece positions, player turns, and other relevant metadata.
6. A success message is displayed, confirming that the game has been loaded.
7. The secondary player (if applicable) also receives a notification that the game has been loaded.

**Post conditions:**

1. The board is altered to the state of the previously saved game.

**Exceptions**:

1. No save file to load: error message
2. Wrong save file loaded: error message

**Priority:** Moderate

**When available:** Within 3rd iteration

**Frequency of use:** Moderately infrequent

**Channel to actor:** Visual feedback notifying player of successful file load and the previously saved match being loaded to current board.

**Secondary Actors:** The other player of the set game.

**Channel to secondary actors:** Visual feedback notifying player of successful file load and the previously saved match being loaded to current board.

**Open Issues:** Should a message occur if unsaved progress is about to be overwritten of the current match?

### Use Case: Tutorial Mode

**Iteration:** 3

**Primary Actor:** Player

**Goal in context:** A player wishes to play checkers but doesn’t know how.

**Preconditions:**

1. Player starts checkers app

**Trigger:** Checkers app is opened

**Scenario:**

1. The player opens the checkers app.
2. If the player is new or has not previously dismissed guidance, the system presents an option to view a tutorial.
3. The tutorial introduces the basic rules of checkers, including piece movement, capturing, and kinging.
4. The system provides interactive or visual demonstrations of gameplay mechanics.
5. The player can choose to skip or exit the tutorial at any time.
6. Once completed or dismissed, the player proceeds to the main menu to start a game.

**Post conditions:**

1. An overlay message is displayed, guiding the player on the basics of checkers.

**Exceptions**:

1. If the player previously dismissed this guide it will not appear unless selected in settings.

**Priority:** Low

**When available:** Within 4rd iteration

**Frequency of use:** Moderately infrequent

**Channel to actor:** Visual feedback notifying the player of rules, orientations, and goal of checkers.

**Secondary Actors:** N/A

**Channel to secondary actors:** N/A

**Open Issues:** Is this necessary to our total product? Should there be an interactive tutorial, a simple text-based guide, or a combination of both? Should there be a help section accessible at any time in case players forget the rules?

### Use Case: Exit Checkers

**Iteration:** 1

**Primary Actor:** Player

**Goal in context:** A player wishes to exit the checkers app.

**Preconditions:**

1. Player has the checkers app open.

**Trigger:** Exit Checkers button is selected from main menu or mid-game settings

**Scenario:**

1. The player has the checkers app open and has either started a game, loaded a game, or is in the main menu.
2. The player selects the exit button on the main menu OR selects the “Exit Checkers” button in settings while a game is started.

**Post conditions:**

1. The player is returned to the main game hosting platform containing all game apps.

**Exceptions**: N/A

**Priority:** High

**When available:** Within 1st iteration

**Frequency of use:** Moderately Frequent

**Channel to actor:** Visual feedback asking player if they are sure they want to exit.

**Secondary Actors:** Other player

**Channel to secondary actors:** If mid-game: Visual feedback notifying player that their opponent has left.

**Open Issues:** Should an auto save occur? Should the exiting player be asked if they wish to save the game? Does exiting return to the main game hosting platform?

### Use Case: Exit Game

**Iteration:** 1

**Primary Actor:** Player

**Goal in context:** A player wishes to exit the checkers game.

**Preconditions:**

1. Player has the checkers app open.
2. A checkers game has been started or loaded.

**Trigger:** Exit Game button is selected from mid-game settings

**Scenario:**

1. The player has the checkers app open and has started a game or loaded a game.
2. The player selects the exit button in settings while a game is started.

**Post conditions:**

1. The player is returned to the checker app menu.

**Exceptions**: N/A

**Priority:** High

**When available:** Within 1st iteration

**Frequency of use:** Moderately Frequent

**Channel to actor:** Visual feedback asking player if they are sure they want to exit.

**Secondary Actors:** Other player

**Channel to secondary actors:** Visual feedback notifying player that their opponent has left.

**Open Issues:** Should an auto save occur? Should the exiting player be asked if they wish to save the game?

### Use Case: Settings

**Iteration:** 2

**Primary Actor:** Player

**Goal in context:** A player wishes to access settings

**Preconditions:**

1. The Checkers app is open

**Trigger:** Settings button is selected from either start menu or mid-game

**Scenario:**

1. The checkers app is open, and a player selects the settings button.

OR

1. The checkers app is open.
2. A game of checkers has been started.
3. The player selects the settings button.

**Post conditions:**

1. The settings are displayed to the player.

**Exceptions**: N/A

**Priority:** Medium

**When available:** Within 2st iteration

**Frequency of use:** Moderately Frequent

**Channel to actor:** Visual feedback opens pop up menu of settings.

**Secondary Actors:** N/A

**Channel to secondary actors:** N/A

**Open Issues:** Should one player opening settings notify another player that they are paused?

### Use case: Move Piece

**Iteration**: 1

**Primary Actor**: Player

**Goal in context**: To move a selected piece from its current position to a valid destination on the board

**Preconditions: It is the current player’s turn, and the selected piece belongs to the current player.**

**Trigger**: The player selects a piece and chooses a destination square via the user interface.

**Scenario**:

1. The player clicks on one of their pieces on the board.
2. The player clicks on one of the squares to indicate their move.
3. If the move is a simple move, the system updates the board by moving the piece.
4. If the move is a capture move, the system removes the opponent's piece and updates the board accordingly.

Once the move is complete, the system updates the game state and switches the turns

**Post conditions:**

1. The board reflects the new position of the moved piece, and the turn is updated to the next player

**Exceptions**:

1. If the player selects a destination that is not valid, the system displays an error message and cancels the move.
2. If the move violates game rules, the system displays an error message and cancels the move.

**Priority**: High

**When available**: During every turn, once a game is initialized.

**Frequency of use**: Every turn in the game.

**Channel to actor**: GUI

**Secondary actors**: Other player of the game when it’s their turn

**Channel to secondary actors**: GUI

**Open issues**: N/A

### Use case: Display Possible Moves

**Iteration**: 2

**Primary Actor**: Player

**Goal in context**: To display the possible moves that can be made by a piece once it has been selected by its owner.

**Preconditions: It is the current player’s turn, and the selected piece belongs to the current player.**

**Trigger**: The player selects a piece by clicking on it.

**Scenario**:

1. The player clicks on one of their pieces on the board.
2. The system calculates the legal moves that can be made with the selected piece, and displays them by visually highlighting the corresponding destination positions on the game board.
3. The player assesses their available options, and chooses the move they wish to make (See ‘Move Piece’ use case).

**Post conditions:**

1. The squares on the board that can be moved to with the selected piece are highlighted.

**Exceptions**: N/A

**Priority**: Moderate

**When available**: Second iteration

**Frequency of use**: Every turn in the game.

**Channel to actor**: GUI

**Secondary actors**: Other player of the game when it’s their turn

**Channel to secondary actors**: GUI

**Open issues**: N/A

### Use case: Game Termination

**Iteration**: 1

**Primary Actor**: Player

**Goal in context**: To end an ongoing game, declaring either a victory for a player, or a draw

**Preconditions: A game is in progress**

**Trigger**: An ongoing game has reached one of two points:

1. A player has captured all of the other players' pieces.
2. Neither player can achieve a winning position from the current game state.

**Scenario**:

1. The system detects that a player has achieved victory, or that the current game state necessitates the declaration of a draw.
2. The game is terminated, with a message displaying the result:
3. The players can choose to exit the game, or reset the board to start a new game.

**Post conditions:**

1. The board is re-initialized with all pieces in correct positions

**Exceptions**:

1. The system fails to detect the conditions necessary for a draw, leading to the game continuing indefinitely.
2. The system detects a draw prematurely, terminating a game from a ‘position’ where it was still possible for either player to achieve a winning position

**Priority**: High

**When available**: 1st iteration

**Frequency of use**: Very frequent. Occurs unconditionally for every game.

**Channel to actor**: GUI

**Secondary actors**: Other participating players

**Channel to secondary actors**:GUI

**Open issues**: N/A

### Use case: Forfeiting

**Iteration**: 1

**Primary Actor**: Player

**Goal in context**: To allow a player to forfeit a game, terminating the game and declaring the other player as the winner automatically.

**Preconditions: A game is in progress**

**Trigger**: A player has decided to forfeit an ongoing game.

**Scenario**:

1. A player decides to forfeit an ongoing game.
2. The player presses the Menu icon, denoted by an appropriate symbol on the corner of the screen, or via the ‘Escape’ key.
3. The user selects the ‘Forfeit’ button, denoted clearly by text and an appropriate color.
4. The user is prompted to confirm their decision via a popup menu, with two options: ‘Cancel’ and ‘Confirm’, with each option appropriately labeled and coloured
5. The user selects the ‘Confirm’ option
6. The game is terminated, and the opposing player is declared as the winner automatically.
7. A popup menu prompts the user with three options: ‘Home’, ‘Quit’, and ‘New Game’

**Post conditions:**

1. The game is successfully terminated.
2. The opposing player is appropriately declared as the winner

**Exceptions**: N/A

**Priority**: High

**When available**: 1st iteration

**Frequency of use**: Infrequent.

**Channel to actor**: GUI

**Secondary actors**: Opposing Player

**Channel to secondary actors**: GUI

**Open issues**: N/A

### Use case: Capture Move

**Iteration**: 1

**Primary Actor**: Player

**Goal in context**: To capture an opponent’s piece by jumping over it

**Preconditions: It is the current player's turn. A player's piece is adjacent diagonally to an opponent’s piece, and the square immediately beyond the opponent’s piece is empty.**

**Trigger**: The player selects a move that involves jumping over an opponent’s piece to capture it.

**Scenario**:

1. The player selects one of their pieces that has an opponent’s piece diagonally adjacent.
2. The player clicks on the destination square beyond the opponent’s piece.
3. The system removes the opponent’s piece from the board.
4. The system updates the board with the moving piece in its new location.
5. The system checks if additional capture moves (multiple jumps) are available from the new position.

If additional captures are available, the system prompts the player to continue the capture sequence. Otherwise, the turn ends and control switches to the opponent.

**Post conditions:**

1. The board is updated to reflect the removal of the opponent’s captured piece(s) and the new position of the moving piece.

**Exceptions**:

1. If the player attempts to capture without a valid adjacent opponent piece or if the landing square is not empty, the system rejects the move and displays an error message.

**Priority**: High

**When available**: During a player's turn whenever a valid capture opportunity exists.

**Frequency of use**: Multiple times per game session

**Channel to actor**: GUI

**Secondary actors**: N/A

**Channel to secondary actors**: N/A

**Open issues**: N/A

### Use case: Display Details

**Iteration**: 2

**Primary Actor**: Player

**Goal in context**: To display additional details about the current gamestate.

**Preconditions: A game is in progress**

**Trigger**: The player actively selects the "Details" in-game button during gameplay or after a move.

**Scenario**:

1. A player presses the “Details” button, located in the in-game GUI..
2. The system retrieves and displays the following details via a popup window:
    - Number of remaining pieces per player.
    - Captured pieces
    - Turn Information
    - Player information
3. The player can peruse these details, analyze it, and make an informed next move.
4. The player can exit the details window via pressing the escape key.

**Post conditions:**

1. The player(s) can access and analyse details provided regarding the current gamestate.
2. The game continues seamlessly after the player exits the details window.

**Exceptions**:

1. No Game in progress: The player attempts to view game details before a game has started, resulting in a message being displayed, such as "No game in progress. Please start a new game.”

**Priority**: Moderate

**When available**: 2nd iteration

**Frequency of use**: Increasingly infrequent relative to the player’s skill level..

**Channel to actor**: GUI

**Secondary actors**: N/A

**Channel to secondary actors**: N/A

**Open issues**: N/A