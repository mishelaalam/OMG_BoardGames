# Use Case: 
In-game Chat
### Iteration: 
Initial 
### Primary Actor: 
Players
### Goal in Context: 
Enable the player to communicate with other players during gameplay through in-game chat.

### Preconditions:
* The system is online and accessible.
* The player is logged into their account.
* The player is in an active game session
### Trigger:
* The player opens the in-game chat interface.
### Scenario:
1.	The player presses a designated button or key to open the in-game chat window.
2.	The player types a message in the chat input field.
3.	The system sends the message to the game’s chat server.
4.	The chat message is displayed to the relevant players in the game session (either to all players or a specific team).
5.	The system updates the chat window in real time to show new incoming messages from other players.
### Exceptions:
* If the player is disconnected from the server during the chat, the message is not sent, and an error message appears prompting the player to check their connection.
* If the player enters a message that violates the platform's terms (e.g., inappropriate language), the system may block the message and display a warning or flag it for review.
* If the chat server experiences downtime, the system displays an error message informing the player to try again later.

### Priority:
 High, as in-game communication is crucial for multiplayer gameplay, team coordination, and player interaction
### When Available:
During an active game session.
### Frequency of Use: 
Frequent.
### Channel to Actor: 
In-game interface (UI), either via chat box, voice chat, or hotkeys
### Secondary Actors: 
Chat server, game session participants.
### Channels to Secondary Actors: 
Real-time message exchange via server infrastructure.
### Open Issues:
* Should the system include an option to mute players or block unwanted messages?
* How should the system handle spam or excessive messaging (e.g., message flood protection)?
* Should there be any content filtering (e.g., censoring offensive language) in the chat system?
