# Use Case Descriptions - GUI Team

## Outside Games
1.[Login Page](#use-case-login-page)
2.[Create New Profile](#use-case-create-new-profile)
3.[Edit Profile](#use-case-edit-profile)
4.[View Own Player Stats](#use-case-view-own-player-stats)
5.[View Another Player's Stats](#use-case-view-another-players-stats)
6.[View Own Win-Loss Record and Achievements](#use-case-view-own-win-loss-record-and-achievements)
7.[View Another Player's Win-Loss Record and Achievements](#use-case-view-another-players-win-loss-record-and-achievements)
8.[Friends Management](#use-case-friends-management)
9.[Recently Played Games](#use-case-recently-played-games)

## Inside Games

<div style="page-break-after: always;"></div>

### Use Case: Login Page

**Iteration:** 1 modification done by Milad

**Primary Actor:** Player

**Goal in Context:** Allow a registered player to access their account.

**Preconditions:**
1. The system is online and accessible.
2. The user has a registered account or an option to create one.

**Trigger:** The player navigates to the login screen and enters their credentials.

**Scenario:**
1. The player enters their username and password.
2. The system verifies the credentials with the authentication database.
3. If valid, the system grants access and loads the player's profile.
4. The system redirects the player to the main dashboard.
5. If the player does not have an account, they can select "Register" to create a new account.

**Exceptions:**
1. If the credentials are incorrect, the system displays an error message and allows retrying.
2. If the authentication server is down, an error message is shown, and the user is prompted to try again later.
3. If the player does not have an account, the system redirects them to the Registration Page to create an account.

**Priority:** High, as logging in is required to access the game platform.

**When Available:** First increment.

**Frequency of Use:** Frequent.

**Channel to Actor:** application interface.

**Secondary Actors:** Authentication database.

**Channels to Secondary Actors:** Secure API request to verify credentials.

**Open Issues:**
1. Should the system prompt users with a "Forgot Username or Password?" option after multiple failed login attempts?
2. How should the system handle failed login attempts? (Should there be a limit before temporary lockout?)

<div style="page-break-after: always;"></div>

### Use Case: Create New Profile

**Iteration:** 1, modification by Nancy

**Primary Actor:** User (Player)

**Goal in Context:** User successfully creates a new profile to access the Online Multiplayer Board Game (OMG) platform.

**Preconditions:**
1. The user has launched the OMG platform.
2. The user is on the login/signup screen. 
3. The system is connected to the backend services.

**Trigger:** The user selects the "Create New Profile" option.

**Scenario:**
1. The system displays a profile creation form with fields for username, password, email (optional), and avatar selection.
2. The user enters the required information and submits the form.
3. The system validates the input:
   - Ensures the username is unique.
   - Ensures the password meets security requirements.
   - Checks for any invalid input.
4. If validation passes, the system creates a new user profile.
5. The system confirms successful profile creation and redirects the user to the dashboard.

**Post conditions:**
1. A new user profile is created and stored in the system.
2. The user is redirected to the main dashboard.

**Exceptions:**
1. Username is already taken:
   - The system prompts the user to choose a different username.
2. Weak password entered:
   - The system prompts the user to enter a stronger password.
3. Network or server issue occurs:
   - The system displays an error message and prompts the user to try again later.

**Priority:** High, because profile creation is essential for accessing the platform and engaging with its core features.

**When Available:** During user registration.

**Frequency of Use:** Every new user registration.

**Channel to Actor:** GUI, Application interface.

**Secondary Actors:** Authentication system.

**Channel to Secondary Actors:** Secure API requests for email verification

**Open Issues:** None.

<div style="page-break-after: always;"></div>

### Use Case: Edit Profile

**Iteration:** 1 modification by Ipshita

**Primary Actor:** Player

**Goal in Context:** Allow a player to update their profile details, such as username, avatar, and bio.

**Preconditions:**
1. The player must be logged into their account.
2. The profile editing feature must be functional.

**Trigger:** The player selects the "Edit Profile" option from their profile page.

**Scenario:**
1. The player navigates to their profile page.
2. The system displays their current profile details.
3. The player selects "Edit Profile."
4. The system allows the player to modify fields such as username, avatar, and bio.
5. The player saves the changes.
6. The system validates and updates the profile.
7. The system displays a confirmation message.

**Exceptions:**
1. If the username is already taken, an error message is displayed.
2. If an invalid input is entered (e.g., special characters in username), the system prompts for corrections.
3. If the update fails due to a server issue, the system displays an error and asks the player to try again later.

**Priority:** High—important for user personalization.

**When Available:** First increment.

**Frequency of Use:** Occasional.

**Channel to Actor:** Application interface.

**Secondary Actors:** Authentication system.

**Channels to Secondary Actors:** Secure API request to update player information.

**Open Issues:**
1. Should there be a limit on username changes?
2. Should profile updates require email verification?

<div style="page-break-after: always;"></div>

### Use Case: View Own Player Stats

**Iteration**: 1, last modification: March 02, 2025 by Mishela A

**Primary actor:** Player

**Goal in context:** The player wants to view their own stats on their profile.

**Preconditions:** The player is logged into their account. 

**Trigger:** The player navigates to their profile page from the home page.

**Scenario:**
1. The player logs in and is on the home page.
2. Player then clicks on their profile icon or name.
3. The player's profile page is loaded.
4. The player's stats (e.g., number of games played, win-loss ratio, recent match history) are displayed somewhere on page.
5. The player can view more details by hovering over or clicking on sections.

**Post Conditions:** The player successfully views their own stats.

**Exceptions:** If the player is inactive, system will time out and log the player out. They will be redirected to the login page.

**Priority:** High.

**When available**: First iteration.

**Frequency of use**: Frequently.

**Channel to actor**: GUI.

**Secondary actors**: None.

**Channels to secondary actors**: None.

**Open issues:** None.

<div style="page-break-after: always;"></div>

### Use Case: View Another Player's Stats

**Iteration**: 1, last modification: March 02, 2025 by Mishela A

**Primary actor:** Player

**Goal in context:** The player wants to view another player’s profile to see their stats.

**Preconditions:** The player they are trying to view has a public profile or the viewer has permission to see it (e.g., they are friends).

**Trigger:** The player attempts to access another player’s profile through one of the following methods:
1. Searching for a username on a search bar located either on the home page or from their profile.
2. Clicking on a friend’s profile from the 'Friends List' located on their profile.
3. Selecting a player from the 'Recently Played With' list located on their profile.
4. Clicking on an opponent’s name in 'Match History' section located on their profile.
5. Selecting a player from the 'Leaderboard' from the chosen game. 

**Scenario:**
1. The player navigates to another user’s profile using one of the available methods.
2. The system retrieves and displays the target player’s profile.
3. The player can see basic details like their stats (games played, win-loss ratio, ranking, recent match history).
4. If the profile is private, a restricted message appears.

**Post Conditions:** The player successfully views another user's stats.

**Exceptions:** 
1. If a searched username does not exist, the system displays an error message.
2. If the player’s profile is private, access is denied with a message.

**Priority:** High.

**When available**: First iteration.

**Frequency of use**: Occasionally. 

**Channel to actor**: GUI.

**Secondary actors**: None.

**Channels to secondary actors**: None.

**Open issues:** 
1. Should the 'Recently Played With' be time-limited (limited to the last 5 matches)?
2. What stats should be hidden with players with privacy settings?
3. What will happen to those private profiles who end up on the leaderboard?

<div style="page-break-after: always;"></div>

### Use Case: View Own Win-Loss Record and Achievements

**Iteration**: 1, last modification: March 02, 2025 by Mishela A

**Primary actor:** Player

**Goal in context:** The player wants to view their own win-loss record and achievements.

**Preconditions:** The player is logged in and has played at least one game. 

**Trigger:** The player navigates to their profile page.

**Scenario:**
1. The player logs in and is on the home page.
2. Player then clicks on their profile icon or name.
3. The player's profile page is loaded.
4. The profile page displays the win-loss record for different games. 
5. Achievements (badges, trophies, milestones) are listed with descriptions. 
6. The player can click on an achievement to see details.

**Post Conditions:** The player successfully views their win-loss record and achievements.

**Exceptions:** If the player has no achievements, a placeholder message will be shown.

**Priority:** Medium.

**When available**: First iteration.

**Frequency of use**: Occasionally.

**Channel to actor**: GUI.

**Secondary actors**: None.

**Channels to secondary actors**: None.

**Open issues:** None.

<div style="page-break-after: always;"></div>

### Use Case: View Another Player's Win-Loss Record and Achievements

**Iteration**: 1, last modification: March 02, 2025 by Mishela A

**Primary actor:** Player

**Goal in context:** The player wants to view another player’s win-loss record and achievements.

**Preconditions:** The player they are trying to view has a public profile or has allowed their stats to be visible.

**Trigger:** The player attempts to access another player’s profile through one of the following methods:
1. Searching for a username on a search bar located either on the home page or from their profile.
2. Clicking on a friend’s profile from the 'Friends List' located on their profile.
3. Selecting a player from the 'Recently Played With' list located on their profile.
4. Clicking on an opponent’s name in 'Match History' section located on their profile.
5. Selecting a player from the 'Leaderboard' from the chosen game.

**Scenario:**
1. The player navigates to another user’s profile using one of the available methods.
2. The profile will show:
   - The player’s win-loss record across different games. 
   - A list of their achievements (e.g., badges, trophies, milestones). 
3. If the profile is private, it restricts access and displays a message.

**Post Conditions:** The player successfully views another user’s win-loss record and achievements.

**Exceptions:** 
1. If the searched player does not exist, an error message is shown.
2. If the profile is private, the system restricts access.
3. If the player has hidden achievements, they will not be displayed.

**Priority:** Medium.

**When available**: First iteration.

**Frequency of use**: Occasionally. 

**Channel to actor**: GUI.

**Secondary actors**: None.

**Channels to secondary actors**: None.

**Open issues:** None.

<div style="page-break-after: always;"></div>

### Use Case: Friends Management

**Iteration:** 1,  by Ipshita

**Primary Actor:** Player

**Goal in Context:** Allow a player to manage their friend list by adding, removing, and accepting friend requests.

**Preconditions:**
1. The player must be logged in.
2. The friend system must be functional.

**Trigger:** The player navigates to the "Friends" tab from their profile.

**Scenario:**
1. The player selects the "Friends" tab.
2. The system displays the player’s current friend list and pending requests.
3. The player performs one of the following actions:
   - Sends a friend request by searching for a player.
   - Accepts or declines a pending request.
   - Removes an existing friend.
4. The system processes the request and updates the friend list accordingly.
5. A confirmation message is displayed.

**Exceptions:**
1. If the player has reached the friend limit, a notification is shown.
2. If the player tries to add an invalid username, an error message is displayed.
3. If the friend system is down, an error message is shown.

**Priority:** Medium—important for social interaction.

**When Available:** First increment.

**Frequency of Use:** Frequent.

**Channel to Actor:** Application interface.

**Secondary Actors:** Friend system, matchmaking system.

**Channels to Secondary Actors:** Friend request database, matchmaking server.

**Open Issues:**
1. Should there be a cooldown for sending friend requests?
2. Should blocking a player also remove them from the friend list?

<div style="page-break-after: always;"></div>

### Use Case: Recently Played Games

**Iteration:** 1 , by Ipshita

**Primary Actor:** Player

**Goal in Context:** Allow a player to view a list of their recently played games, including match details.

**Preconditions:**
1. The player must have participated in at least one game session.
2. The match history system must be functional.

**Trigger:** The player navigates to their profile page and selects "Recently Played Games."

**Scenario:**
1. The player selects the "Recently Played Games" tab.
2. The system retrieves and displays a list of recent matches.
3. The player can click on a game to view details such as:
   - Opponent’s username.
   - Date and time of the match.
   - Final result (win/loss/draw).
4. If the player selects a match, the system loads and displays relevant statistics.

**Exceptions:**
1. If no matches have been played, a message is displayed indicating no recent games.
2. If the match history data is unavailable, an error message is shown.

**Priority:** Medium—useful for tracking progress.

**When Available:** First increment.

**Frequency of Use:** Occasional.

**Channel to Actor:** Application interface.

**Secondary Actors:** Match history system.

**Channels to Secondary Actors:** Game database, player profile system.

**Open Issues:**
1. Should match history include replay functionality?
2. How many recent matches should be stored?  

<div style="page-break-after: always;"></div>