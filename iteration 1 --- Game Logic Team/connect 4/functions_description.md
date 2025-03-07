## Function Descriptions

**Classes:**

**gameController**

startGame()
- Starts the game by initializing an empty board and designating Player 1 and Player 2
switchPlayer()
- Once a piece has been placed and the column selection is valid, switch turns to the next player
playTurn() 
- Calls current player and allows them to place a piece on the board
checkGameStatus()
- Call board to check the status of the game
dropPiece()
- The system will select a player at random to be Player 1 and by default, the other player will be Player 2
makeMove()
- Gets input from player compared to board


**Board**
setDimensions() 
- Allows the user to select from preset board sizes (to allow elo)
isWin()
- Calls checkBoard to check if there are 4 in a row, returns a boolean hasWin if a winner is detected
isDraw()
- Checks if the board is full and there is no winner made by the last piece played
displayBoard()
- Takes the board dimensions specified by the player in setDimensions() and creates the empty board
dropPiece()
- The player will select a square to place their piece
checkValidMove()
- Checks if the column the user has selected is not full and the piece can be placed in an empty square
checkNextEmptySlot()
- Check for the column the player selected and put the piece in the next empty row in the column
isColumnFull()
- If the column is full, the player must choose another column


**Pieces**
colour()
- RED is 0, Black is 1


**checkBoard**
checkVertical()
checkHorizontal()
checkLeftDiagonal()
checkRightDiagonal()

- These should return a boolean if a four in a row is detected at any time to declare a winner

**Player**


