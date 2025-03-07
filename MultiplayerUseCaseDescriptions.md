**Use Case**:  
	Log in

Iteration:  
	1

Primary Actor:  
	Player

Goal in context:  
	To access a player profile

Preconditions:  
	Player has opened the game application. No player profile is already logged in.

Trigger:  
	Player selects the “Log In” button

Scenario:

1. Player selects the “Log In” button.   
2. Player enters their username and password.  
3. Server checks username and password pair with user database.  
4. (if login successful) Application opens, indicating which profile is logged in.  
   (if login failed) player is prompted to try login again up to two more times. If three total failed login attempts, no logins can be attempted for 5 minutes (server does not verify username and password) – a message indicating this is displayed to the user.   
5. Player proceeds to use game application

Post conditions:  
	Current Player is updated. Player profile is displayed.

Exceptions:

1. Server is down: They are prompted to try again later.  
2. Log in fails three times, system shuts down for 5 minutes.

Priority:  
	High priority. This is something that players need to do to access the game application.

When available:  
	First iteration

Frequency of use:  
	Intermittently, once per opening of game application 

Channel to actor:  
	Player to server to database to player.

Secondary actors:  
	None

Channel to secondary actors:  
	None

Open issues:  
	\- Will there be a “Stay Logged In” option?

---

****Use Case****:  
	Log out

Iteration:  
	1

Primary Actor:  
	Player

Goal in context:  
	To log out of player profile.

Preconditions:  
	Player has opened the game application and logged in.

Trigger:  
	Player selects the “Log Out” button

Scenario:

      1\. Player selects the “Log Out” button. 

      2\. System logs out the player from the application.

Post conditions:  
	Current Player is updated. Player profile is displayed.

Exceptions:

- Server is down: They are prompted to try again later.

Priority:  
	High priority. This is something that players need to do to access the game application.

When available:  
	First iteration

Frequency of use:  
	Intermittently, once per opening of game application 

Channel to actor:  
	Through opening page of game application

Secondary actors:  
	None

Channel to secondary actors:  
	N/A

Open issues:  
	N/A

---

**Use Case**: Display 

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	Allow users to view relevant information retrieved by the system

Preconditions: 

- Player has opened the game application and logged into their profile

Trigger:  
Player initiates display functionality by finding display options and chooses either “Friends”, “Games Played”, “Statistics”, or “Win/Loss Records”. 

Scenario:

1. Player finds the Display options   
2. The player chooses their desired information to display  
   1. “Friends” \- List of friends, possibly people they have played with before  
   2. “Games Played” \- List of recent games played   
   3. “Statistics” \- Information gathered based off the players performance in the games  
   4. “Win/Loss Records” \- A summary of the players victories and defeats   
3. The server fetches the corresponding information  
4. The desired information is displayed for the user  
5. If the requested information does not exist, the system presents a fallback state (e.g. an empty list and a message for the user. Possibly “No Recent Games”)

Post conditions: Requested information is displayed for the user. 

Exceptions:

1. No relevant information is available for display  
2. Server is down  
   

Priority:  
	Moderate. Not necessary for application, but would improve user experience. 

When available:  
	2nd Iteration

Frequency of use:  
	Varies between players. Can be used frequently or occasionally, depending on the player. 

Channel to actor:  
	N/A

Secondary actors:  
	N/A  
Channel to secondary actors:  
	N/A  
Open issues:  
N/A

---

**Use Case**: Display win/loss record

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	Allow users to view a clear summary of their previous wins and loses from their past games. 

Preconditions: 

- Player has opened the game application and logged into their profile  
- The player has participated in at least one game.

Trigger:  
Player selects the “Win/Loss Records” button.

Scenario:

1. Player locates Display options.  
2. Player selects the “Win/Loss Record” button  
3. The server fetches the information and processes the information, calculating the total wins and loses  
4. The Win/Loss Record is displayed on the screen 

Post conditions: The Win/Loss Record is displayed for the player

Exceptions:

1. A new player or does not have previous games. Therefore, no existing ‘Game History’ will exist.  
2. The server is not able to retrieve the game history information.

Priority:  
	Moderate. Not necessary for application, but would improve user experience. 

When available:  
	2nd Iteration

Frequency of use:  
	Varies between players. Can be used frequently or occasionally, depending on the player. 

Channel to actor:  
	N/A

Secondary actors:  
	N/A  
Channel to secondary actors:  
	N/A

Open issues:  
	N/A

---

**Use Case**: Display Games Played 

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	Allow users to view a history of their games played

Preconditions: 

- Player has opened the game application and logged into their profile  
- The player has participated in at least one game.

Trigger:  
Player selects the “Games Played” button.

Scenario:

1. Player locates Display options.  
2. Player selects the “Games Played” button  
3. The server retrieves and formats the data into a list of the games played  
4. The games history is displayed on the screen 

Post conditions: The Games Played record is displayed for the player

Exceptions:  
A new player or does not have previous games. Therefore, no past win/loss record.  
The server is not able to retrieve the Win/Loss information.

Priority:  
	Moderate. Not necessary for application, but would improve user experience. 

When available:  
	2nd iteration

Frequency of use:  
	Varies between players. Can be used frequently or occasionally, depending on the player. 

Channel to actor:  
	N/A

Secondary actors:  
	N/A  
Channel to secondary actors:

Open issues:

- How long should the server keep this information for?   
  - How often will this be updated?  
- Does the server keep detailed information of the game summary, or just the name of the game? 

---

**Use Case**: Display Player Statistics

Iteration:  
	2  
    
Primary Actor:  
	Player

Goal in context:  
	To allow the user to access and view relevant information based on their activity over time.   
	  
Preconditions: 

- The player would have to participate in enough games in order to ensure accurate data. 	  
- Player has opened the game application and logged into their profile

Trigger:  
	Player selects “Statistics” button

Scenario:

1. Player locates Display options.  
2. Player selects the “Statistics” button  
3. The server fetches the information and processes the information, calculating the players statistics based on their performance  
4. The player statistics is displayed on the screen  

Post conditions: The player stats is displayed for the player

Exceptions:

1. A new player or does not have previous games. Therefore, no player statistics are available.  
2. The server is not able to retrieve the Player Statistics information.

Priority:  
	Moderate. Not necessary for application, but would improve user experience. 

When available:  
	2nd Iteration

Frequency of use:  
Varies between players. Can be used frequently or occasionally, depending on the player.   
	  
Channel to actor:  
	User Interface (Online multiplayer board game platform)

Secondary actors:  
	N/A

Channel to secondary actors:  
N/A	

Open issues:  
	How specific is the player stats \- will it be organized by game? Or just overall performance?

---

**Use Case**: Display Friends

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	Allow users to view all their friends

Preconditions: 

- Player has opened the game application and logged into their profile  
- The player has to have at least one friend

Trigger:  
Player selects the “Friends” button.

Scenario:

1. Player locates Display options.  
2. Player selects the “Friends” button  
3. The server retrieves and formats the data into a list of their friends  
4. Displays the user’s friends on the screen 

Post conditions: The list of friends is displayed for the player

Exceptions:

1. The server is not able to retrieve the players friends   
2. The user has not added any friends yet  
     
   

Priority:  
	Moderate. Not necessary for application, but would improve user experience. 

When available:  
	2nd Iteration

Frequency of use:  
	Varies between players. Can be used frequently or occasionally, depending on the player. 

Channel to actor:  
	N/A

Secondary actors:  
	N/A  
Channel to secondary actors:

Open issues:

1. Should there be an added feature to add friends, remove friends and accept friend requests or is it strictly supposed to display friends?

---

**Use Case**: Create Profile

Iteration:  
	2

Primary Actor:  
	User

Goal in context:  
	Allows a user to create an account on the online database, where they can set a password and username to log into their account in the future

Preconditions:   
	The player has a valid email address, and chooses a password that fits the authentication components

Trigger:  
The player selects the “create an account” option after loading the OMG platform for the first time

Scenario:

1. The player is prompted to enter an email, username and password   
2. The data is sent to the Server  
3. The username is defined as a key within the userData base  
4. The password is encrypted  
5. The user, email and password is stored in the appropriate databases, along with the creation of game stats  
6. The server communicates back to the player that their account is created

Post conditions: The user can now sign in and become a player

Exceptions:

- A username is currently taken: in which the user will need to select a new username  
- The username/password contains inappropriate characters (/,\\,punctuation as defined in the username and password screen) or does not fit the set conventions (min 6 characters): The user will be prompted to submit a new username/password  
- The server is currently down: The user will be prompted to try again later

Priority:  
	High, has to be accomplished by most users, unless they sign in as a guest

When available:  
	2nd Iteration

Frequency of use:  
	Once per player, most users will do 

Channel to actor:  
	Player to Client to Userdata to realtimesync to Player

Secondary actors:  
	N/A  
Channel to secondary actors:

Open issues:

1. Can some profiles be private?

---

**Use Case**: Manage Account

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	Allows a player to edit and manage the components of their account. This will take them to a screen where they will have control of those components

Preconditions:   
	The player has made an account 

Trigger:  
The player selects the account and goes to “manage account”

Scenario:

1. The player is prompted to enter their password to authenticate that they are the player in question  
2. The password they submit is sent to the server and database  
3. If the information is correct, the server communicates that it is ready to move to the next stage

Post conditions: The user can now select their next option

Exceptions:

- They get their password incorrect: they are prompted to retry to enter their passcode  
- Server is down: They are prompted to try again later

Priority:  
	Medium, will be accomplished by some players

Frequency of use:  
	At players discretion

Channel to actor:  
	Player to Client to Server to database to Player

Secondary actors:  
	N/A  
Channel to secondary actors:

Open issues:

---

**Use Case**: Delete account

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	Allows a player to remove their account. 

Preconditions:   
	The player has made an account and has signed in to manage accounts

Trigger:  
The player selects the delete account button

Scenario:

1. The player is asked if they are sure if they want to delete the account, as it is permanent  
2. If yes, the indicator is sent to the server, and the database is accessed  
3. The username and password, along with all their stats and data are removed from the userData  
7. The players account is deleted (the username key is removed)  
8. The player is communicated this by the server

Post conditions: The user no longer has an account

Exceptions:

- They indicate no, and they are brought back to the manage account screen   
- Server is down: They are prompted to try again later

Priority:  
	Low, will be accomplished by few players (hopefully)

Frequency of use:  
	At players discretion

Channel to actor:  
	Player to client to server to database to realtimesync to user

Secondary actors:  
	N/A  
Channel to secondary actors:

Open issues:

---

**Use Case**: Change password

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	Allows a player to change their password

Preconditions:   
	The player has made an account and has signed in to manage accounts

Trigger:  
The player selects the change password account button

Scenario:

1. The player is prompted to a new password and enter their old password  
2. A confirmation email is sent to give the player permission to change their password  
3. This password is encrypted  
4. The data is sent to the Server  
5. This data is sent to a the userData database  
6. The username is found, and the associated password is replaced with the encrypted password  
7. The server communicates back to the player that their password is changed

Post conditions: The player’s password is changed

Exceptions:

- The password contains inappropriate characters (/,\\,punctuation as defined in the username and password screen) or does not fit the set conventions (min 6 characters): The user will be prompted to submit a new password  
- The server is currently down: The user will be prompted to try again later

Priority:  
	Low, will be accomplished by few players

Frequency of use:  
	At players discretion

Channel to actor:  
	Player to client to server to database to realtimesync to player

Secondary actors:  
	N/A  
Channel to secondary actors:

Open issues:

---

**Use Case**: Change username

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	Allows a player to change their username

Preconditions:   
	The player has made an account and has signed in to manage accounts

Trigger:  
The player selects the change username account button

Scenario:

1. The player is prompted to a new username and enter their old password  
2. The data is sent to the Server  
3. This data is sent to a username and password database  
4. The username is found, and key will be changed  
5. The server communicates back to the player that their username is changed

Post conditions: The player’s username is changed

Exceptions:

- The username contains inappropriate characters (/,\\,punctuation as defined in the username and password screen) or isn’t unique: the player is prompted to try a new username  
- The server is currently down: The user will be prompted to try again later

Priority:  
	Low, will be accomplished by few players  
Frequency of use:  
	At players discretion

Channel to actor:  
	Player to Client to Server to Database to Realtimesync to Player

Secondary actors:  
	N/A  
Channel to secondary actors:

Open issues:

---

**Use Case**:  
	Add Friend

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	To add another player as a Friend.

Preconditions:  
	Player has opened the game application and logged into their profile.

Trigger:  
	Player selects the “Add a Friend” button.

Scenario:

1. Player selects the “Add a Friend” button. Or click the profile when playing w randos. And then click “Add friend”   
2. Player searches the username of a potential Friend into the Friend search bar.  
3. Server searches the player database for corresponding username.  
4. (if username match successful) username is provided to player. Player can select that username to send a request to add Friend. Other player is notified of the request.

   (if username search failed to provide a match) search bar indicates that no matching username was found and is prompted to try another username.

5. If Friend request is accepted by the other player, the two players have a Friend relationship, which is stored in the server.

Post conditions:  
	A friend request has been sent, that player is notified of the request, then a Friend relationship may or may not be added.

Exceptions:

- Server is down: They are prompted to try again later.  
- Username provided by the player is not found.

Priority:  
	Medium priority. It is a requirement,  but not needed immediately.

When available:  
	2nd iteration

Frequency of use:  
	Moderate, depends on the player 

Channel to actor:  
	Player to server to database to player.

Secondary actors:  
	None

Channel to secondary actors:  
	None

Open issues:  
	N/A

---

**Use Case**:  
	Remove Friend

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	To remove another player from being Friends.

Preconditions:  
	Player has opened the game application and logged into their profile. Player has at least one Friend added.

Trigger:  
	Player selects the remove friend button/symbol.

Scenario:

1. Player navigate to the Friends display.  
2. Player selects the remove friend button/symbol.   
3. Friend relationship is removed, server updates these detailsServer searches the player database for corresponding username.

Post conditions:  
	A Friend relationship is removed. 

Exceptions:

- Server is down: They are prompted to try again later.

Priority:  
	Medium priority. It is a requirement,  but not needed immediately.

When available:  
	2nd iteration

Frequency of use:  
	Rarely, depends on the player 

Channel to actor:  
	Player to server to database to player.

Secondary actors:  
	None

Channel to secondary actors:  
	None

Open issues:  
	N/A

---

**Use Case**:  
	Send Game Invite 

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	To send a game invitation to a Friend player.

Preconditions:  
	Player has opened the game application and logged into their profile. Player has at least one Friend added.

Trigger:  
	Player selects a game and selects “Send to…” to send to a Friend.

Scenario:

1\. Player navigates to the available games.

2\. Player selects the “Send to…” button.

3\. Server retrieves the player’s Friends list, which is displayed to the Player.

4\. Player selects a Friend to invite to send the game invite to.

5\. Game invitation is sent to the selected Friend, Friend may be notified.

Post conditions:  
	A game invitation is sent to a Friend. 

Exceptions:

- Server is down: They are prompted to try again later.  
- Friend’s account has been deleted: Player is notified

Priority:  
	Medium priority. It is a requirement, but not needed immediately.

When available:  
	2nd iteration

Frequency of use:  
	Rarely, depends on the player 

Channel to actor:  
	Player to server to database to player

Secondary actors:  
	None

Channel to secondary actors:  
	None

Open issues:  
	N/A

---

**Use Case**:  
	 View User Profiles

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	To view the profiles of other players on the gaming application.

Preconditions:  
	Player has opened the game application and logged into their profile. Player has either joined at least one game or views the leaderboard of a game.

Trigger:  
	Player clicks on the profile of another player.

Scenario:

1\. Player has joined a game and can click on the profile of their opponent or player views the leaderboard of a game and clicks on a profile.

2\. Server pulls the details of the other player and displays it.

3\. Player can view details of profile (ranks, ranks, win/loss records).

Post conditions:  
	Player can view details of profile. 

Exceptions:

- Server is down: They are prompted to try again later

Priority:  
	Low priority. It is a requirement, but not urgent.

When available:  
	2nd iteration

Frequency of use:  
	Depends on the player, can be moderate.

Channel to actor:  
	Player to server to database to player

Secondary actors:  
	None

Channel to secondary actors:  
	N/A

Open issues:  
	1\. Should there be restrictions on viewing profiles? Can some profiles be private?

---

**Use Case**:  
	 View Ranks

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	To view the ranking of other players on the gaming application.

Preconditions:  
	Player has opened the game application and logged into their profile. Player has clicked on a profile of another player.

Trigger:  
	Player clicks on the profile of another player.

Scenario:

1\. Player clicks on the profile of another player.

2\. Server pulls the details of the other player. The information (including ranking) is displayed.

3\. Player views the ranking of the other player.

Post conditions:  
	Ranking of the other player is displayed.

Exceptions:

- Server is down: They are prompted to try again later

Priority:  
	Low priority. It is a requirement, but not urgent.

When available:  
	2nd iteration

Frequency of use:  
	Depends on the player, can be moderate.

Channel to actor:  
	Player to server to database to player

Secondary actors:  
	None

Channel to secondary actors:  
	None

Open issues:  
	N/A

---

**Use Case**:  
	 View Current Status

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	To view the current status of other players on the gaming application.

Preconditions:  
	Player has opened the game application and logged into their profile. Player has clicked on a profile of another player.

Trigger:  
	Player clicks on the profile of another player.

Scenario:

1\. Player clicks on the profile of another player or player.

2\. Server pulls the details of the other player. The information (including status) is displayed.

3\. Player views the status of the other player.

Post conditions:  
	Status of the other player is displayed.

Exceptions:

- Server is down: They are prompted to try again later

Priority:  
	Low priority. It is a requirement, but not urgent.

When available:  
	2nd iteration

Frequency of use:  
	Depends on the player, can be moderate.

Channel to actor:  
	Player to server to database to player.

Secondary actors:  
	None

Channel to secondary actors:  
	None

Open issues:  
	N/A

---

**Use Case**:  
	 View Recent Games

Iteration:  
	2

Primary Actor:  
	Player

Goal in context:  
	To view the recent games status of other players on the gaming application.

Preconditions:  
	Player has opened the game application and logged into their profile. Player has clicked on a profile of another player.

Trigger:  
	Player clicks on the profile of another player.

Scenario:

1\. Player clicks on the profile of another player 

2\. Server pulls the details of the other player. The information (including recent games) is displayed.

3\. Player views the 5 most recent games of the other player.

Post conditions:  
	Status of the other player is displayed.

Exceptions:

- Player to server to database to player.

Priority:  
	Low priority. It is a requirement, but not urgent.

When available:  
	2nd iteration

Frequency of use:  
	Depends on the player, can be moderate.

Channel to actor:  
	Player to server to database to player.

Secondary actors:  
	None

Channel to secondary actors:  
	None

Open issues:  
	N/A

---

**Use Case**:  
	Update User Data

Iteration:  
	2

Primary Actor: Player  
	

Goal in context:

To update the user information	

Preconditions:  
	Player has opened the game application and logged into the profile. Player clicked on viewing the profile.

Trigger:  
	Player clicked on the button to update a specific parts of the information (e.g name, etc.)

Scenario:

1\. Player navigate to the games.

2\. Player selects user information display

	3\. Player selects the edit information button/symbol

	4\. Player edits the desired information

	5\. Sync the new edited information to the user information.

Post conditions:  
	User information is updated

Exceptions:

Player cannot update to a new username that has been created by other player

Priority:  
	Low priority, not too many players need to update their information

When available:  
	2nd iteration

Frequency of use:  
	Rarely, depends on the player 

Channel to actor:  
	Through “User Information” section of Display

Secondary actors:  
	None

Channel to secondary actors:  
	None

Open Issues:

	N/A

---

**Use Case**:  
	Sync Data to User

Iteration:  
	2

Primary Actor: Player  
	

Goal in context:

Sync data to their respective users between client and server	

Preconditions:  
	Client has successfully logged into their account, connected to the server, and the server is listening for sync requests

Trigger:  
	Client executes an action requiring synchronization with the server data

Scenario:

1. User initiates a sync request (syncUserData() in realTimeSync) by performing actions that alter/update data    
2. NetworkManager communicates this request to the server  
3. Server retrieves latest user data from UserData  
4. Server sends updated data back to client  
5. Client updates local records based on data from the server  
6. If there are discrepancies between data, resolveConflict() runs to ensure most recent updated data is correct  
7. realTimeSync confirms sync and displays updated information

Post conditions:

- Players user data is updated and valid  
- Any conflicts are resolved accordingly  
- Server and client data  

Exceptions:

- Connection to server is compromised  
- Server takes too long to sync complex/substantially large data  
- Persistent data conflict, attempts to sync further fail

Priority:  
High \- Crucial to the basic functionality of data consistency between client(s) and server(s) while playing multiplayer games

When available:

2nd iteration

Frequency of use:  
Quite often, used consistently amongst all clients

Channel to actor:  
Client UI \- interactive buttons and other features that result in a change in data

Secondary actors:  
Server \- processes data updates

realTimeSync \- handles data consistency and manages conflicts

Channel to secondary actors:  
networkManager- network facilitates the transfer of data between client and server

Open Issues:

- Should sync be manual or updated automatically? What features are considered necessary for updating data?  
- How are data conflicts prioritized when multiple occur in a given update?

---

**Use Case**: Get User Data

Iteration: 1

Primary Actor: Server

Goal in Context: to get user data and send it to the requester

Precondition:

- The server is connected to the network  
- The server is connected to the database

Trigger:

- The client sends a request for user data

Scenario:

- The client puts in a request to get user data  
- The client sends the request to the server  
- The server acknowledges the request and verify the user authentication status  
- The server pulls the data of requested user from the database  
- If user exists, the server sends the data back to the client  
- If user does not exists, the server sends a no user found error  
- The client gets the user data or error from the server and displays the data accordingly

Postcondition:

- The client receives the requested user data if user exists  
- The client receives an error about how the user does not exists

Exception:

- If user authentication failed, client will not relay the request to the server (returns authentication error)  
- If user does not exists, server sends user does not exists to client  
- If network failed, client will timeout after a certain time  
- If server failed, server will throw an server error, or client does a timeout if server does not respond  
- If the database failed, server sends a database error to client (internal error)

Priority: High \- user needs to be able to fetch other user data for multiplayer gaming

When Available: First Iteration

Frequency of Use: Occasional \- when user searches for other user

Channel to Actor: Client \- Server network connection

Secondary Actor: User Database

Channel to Secondary Actor: Server \- Database Connection

Open Issues:

- Should the server use cache or a proxy server to store user data for efficiency?  
- How much information is stored and sent when a client requests another user's data?  
- Should the server store a log of user and user request for added security?

---

**Use Case**: Set status

Iteration: 1

Primary Actor: Player

Goal in Context: Sets whether the profile is online, in a game or offline

Precondition:

- The player has a profile

Trigger:

- The player’s availability changes (they log in, log out, enter a game)

Scenario:

- The client tells the server the player has changed their status  
- The server accesses the user data  
- The user data accesses the status component  
- Changes the user data to fit the set status options (in game, online, offline)  
- The server syncs this with the client

Postcondition:

- The server now displlayes the changed status

Exception:

- The server is down: The user will be prompted to try again

Priority: Medium, will be accessed a lot but not a necessary feature

When Available: First Iteration

Frequency of Use: Always

Channel to Actor: Player \-Client \- Server \- Player

Secondary Actor: User Database, Server

Channel to Secondary Actor: Server \- Database Connection

Open Issues:

- Is this an enumerator? Or can there be other data displayed (playing a game against blank)?

 

