## Use Case: Choose place to place piece

**Iteration:** 1

**Primary Actor:** Player.

**Goal in context:** Place a connect 4 piece at a selected column.

**Preconditions:** It is the player's turn and the game is currently being played.

**Trigger:** The player clicks on the column they want to place to connect 4 piece.

**Scenario:**

1. The player is in a game of connect 4, they want to place their piece at a certain point, they click on that location or that column.

2. The game checks whether the move is a valid move.

**Postconditions:** The piece is moved to the lowest point in the column, the move is communicated with the server, the turn is passed onto the other player.

**Exceptions:**

1. Invalid move: If an invalid move is selected, nothing will occur and the player can try again.

**Priority:** High. 

**When available:** 1st iteration.

**Frequency of Use:** Once per turn.

**Channel to Actor:** Player to game to server to next player.

**Secondary Actors:** Multiplayer Server.

**Channel to Secondary Actors:** N/A.

**Open Issues:** None.

-----------------------------------------------------------------------
## Use Case: Winner determined

**Iteration:** 1

**Primary Actor:** Game.

**Goal in context:** A player has won the game, a winner screen is displayed.

**Preconditions:** A player's turn has just ended.

**Trigger:** The player makes a move, and it is valid

**Scenario:** 

1. The player has placed a piece, and the game determined they have a connect 4.
2. A winner screen is displayed, showing the winner.

**Postconditions:** The win is sent to the server, which communicates to the other player, displaying a lost screen.

**Exceptions:**

1. They did not win-> If the player did not have a connect 4, this use case is not accessed.

2. The server is down -> The player is kicked from the online game, and prompted that the server is down, and to access later.

**Priority:** High.

**When available:** 1st iteration.

**Frequency of Use:** Once per game.

**Channel to Actor:** Game to server to Player 1 and Player 2.

**Secondary Actors:** Player 1, Player 2, Server.

**Channel to Secondary Actors:** N/A.

**Open Issues:** None.

-----------------------------------------------------------------------
## Use Case: Is valid?

**Iteration:** 1

**Primary Actor:** Game.

**Goal in context:** The game tries to place a piece, and the logic checks if it is a valid move.

**Preconditions:** Two players are playing a game of connect 4.

**Trigger:** The player has just tried to place a piece.

**Scenario:**

1. The player tried to place a piece, the game checks to see if the move is valid.

2. The game checks whether the piece is in the board, or if that column of the board is full.

**Postconditions:** 

1. If the move is valid, the move will be placed, and sent to the server to the second player.

2. If the move is invalid, a small audio will play that indicates an invalid move, and the user will be prompted to try a new move.

**Exceptions:** None.

**Priority:** High.

**When available:** 1st iteration.

**Frequency of Use:** Once per turn.

**Channel to Actor:** Game to server to Player 1 and Player 2.

**Secondary Actors:** Player 1, Player 2, Server.

**Channel to Secondary Actors:** N/A.

**Open Issues:** None.

-----------------------------------------------------------------------
## Use Case: Place down column

**Iteration:** 1

**Primary Actor:** Game.

**Goal in context:** The piece is placed at the next point down in the column if valid, mimicking how a piece moves in the game.

**Preconditions:** A player places a piece, and the move is valid.

**Trigger:** The player has placed a piece at a valid position.

**Scenario:**

1. The piece checks whether the place on the board below is a valid move, if so it moves to that place, and checks if the next lowest place is valid.

2. When the piece can not go any further down, it stores the piece at that place in the board.

**Postconditions:** The piece is placed, and the change is communicated to the server, and the next move is passed to the other player.

**Exceptions:** The server is down: the player is kicked from the online game, and prompted that the server is down, and to access later.

**Priority:** High.

**When available:** 1st iteration.

**Frequency of Use:** At least once per turn, at max the same amount of times as there are columns.

**Channel to Actor:** Game to server to Player 1 and Player 2.

**Secondary Actors:** Player 1, Player 2, Server.

**Channel to Secondary Actors:** N/A.

**Open Issues:** None

-----------------------------------------------------------------------
## Use Case: Invalid placement sound

**Iteration:** 1

**Primary Actor:** Player.

**Goal in context:** When an invalid placement is chosen, a sound is sent to the speakers of the player system, and a sound is played that indicates an incorrect move was made.

**Preconditions:**  A player tries to place a piece.

**Trigger:** The player has placed a piece at an invalid position.

1. The game sends a sound to the speakers of the system the player is using.

2. The speaker makes a sound.

**Exceptions:** The players systems speaker does not work: the player does not receive a sound signal, but the game does not allow them to place the piece at that location.

**Priority:** High.

**When available:** 1st iteration.

**Frequency of Use:** Every time the player chooses an incorrect location.

**Channel to Actor:** Game to speaker to Player 1.

**Secondary Actors:** Speaker.

**Channel to Secondary Actors:** N/A.

**Open Issues:** None

-----------------------------------------------------------------------
## Use Case: Timer runs out

**Iteration:** 1

**Primary Actor:** Player.

**Goal in context:** When running online ranked play, a timer class is created. The timer is only activated on the player's turn, until they make a valid move. The timer, when it runs out, will give the other player the win.

**Preconditions:**  A player is playing an online game of connect 4.

**Trigger:** The player has taken too long and the timer runs out.

1. The game indicates that the other player has won on time.

2. The game ends.

**Exceptions:** The server is down: The player is kicked from the online game, and prompted that the server is down, and to access later.

**Priority:** High.

**When available:** 1st iteration.

**Frequency of Use:** Every time the timer runs out.

**Channel to Actor:** Game to server to Player 1 and Player 2.

**Secondary Actors:** Speaker.

**Channel to Secondary Actors:** N/A.

**Open Issues: None**

-----------------------------------------------------------------------

