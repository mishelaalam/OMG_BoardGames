# Use Case Descriptions
- **Edit Profile**
- **Manage Friends**
- **Recently Played Games**

---

# 1: Use Case - Edit Profile

### Iteration: 1

### Primary Actor:  
Player  

### Goal in Context:  
Allow a player to update their profile details, such as username, avatar, and bio.  

### Preconditions:  
- The player must be logged into their account.  
- The profile editing feature must be functional.  

### Trigger:  
- The player selects the "Edit Profile" option from their profile page.  

### Scenario:  
1. The player navigates to their profile page.  
2. The system displays their current profile details.  
3. The player selects "Edit Profile."  
4. The system allows the player to modify fields such as username, avatar, and bio.  
5. The player saves the changes.  
6. The system validates and updates the profile.  
7. The system displays a confirmation message.  

### Exceptions:  
- If the username is already taken, an error message is displayed.  
- If an invalid input is entered (e.g., special characters in username), the system prompts for corrections.  
- If the update fails due to a server issue, the system displays an error and asks the player to try again later.  

### Priority:  
High—important for user personalization.  

### When Available:  
First increment.  

### Frequency of Use:  
Occasional.  

### Channel to Actor:  
Application interface.  

### Secondary Actors:  
Authentication system.  

### Channels to Secondary Actors:  
Secure API request to update player information.  

### Open Issues:  
- Should there be a limit on username changes?  
- Should profile updates require email verification?  

---

# 2: Use Case - Friends Management

### Iteration: 1

### Primary Actor:  
Player  

### Goal in Context:  
Allow a player to manage their friend list by adding, removing, and accepting friend requests.  

### Preconditions:  
- The player must be logged in.  
- The friend system must be functional.  

### Trigger:  
- The player navigates to the "Friends" tab from their profile.  

### Scenario:  
1. The player selects the "Friends" tab.  
2. The system displays the player’s current friend list and pending requests.  
3. The player performs one of the following actions:  
   - Sends a friend request by searching for a player.  
   - Accepts or declines a pending request.  
   - Removes an existing friend.  
4. The system processes the request and updates the friend list accordingly.  
5. A confirmation message is displayed.  

### Exceptions:  
- If the player has reached the friend limit, a notification is shown.  
- If the player tries to add an invalid username, an error message is displayed.  
- If the friend system is down, an error message is shown.  

### Priority:  
Medium—important for social interaction.  

### When Available:  
First increment.  

### Frequency of Use:  
Frequent.  

### Channel to Actor:  
Application interface.  

### Secondary Actors:  
Friend system, matchmaking system.  

### Channels to Secondary Actors:  
Friend request database, matchmaking server.  

### Open Issues:  
- Should there be a cooldown for sending friend requests?  
- Should blocking a player also remove them from the friend list?  

---

# 3: Use Case - Recently Played Games

### Iteration: 1

### Primary Actor:  
Player  

### Goal in Context:  
Allow a player to view a list of their recently played games, including match details.  

### Preconditions:  
- The player must have participated in at least one game session.  
- The match history system must be functional.  

### Trigger:  
- The player navigates to their profile page and selects "Recently Played Games."  

### Scenario:  
1. The player selects the "Recently Played Games" tab.  
2. The system retrieves and displays a list of recent matches.  
3. The player can click on a game to view details such as:  
   - Opponent’s username.  
   - Date and time of the match.  
   - Final result (win/loss/draw).  
4. If the player selects a match, the system loads and displays relevant statistics.  

### Exceptions:  
- If no matches have been played, a message is displayed indicating no recent games.  
- If the match history data is unavailable, an error message is shown.  

### Priority:  
Medium—useful for tracking progress.  

### When Available:  
First increment.  

### Frequency of Use:  
Occasional.  

### Channel to Actor:  
Application interface.  

### Secondary Actors:  
Match history system.  

### Channels to Secondary Actors:  
Game database, player profile system.  

### Open Issues:  
- Should match history include replay functionality?  
- How many recent matches should be stored?  
