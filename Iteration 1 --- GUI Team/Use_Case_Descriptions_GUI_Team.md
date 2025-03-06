# Use Case Descriptions - GUI Team

## Outside Games

1. [Login Page](#use-case-login-page)
2. [Create New Profile](#use-case-create-new-profile)
3. [Edit Profile](#use-case-edit-profile)
4. [View Own Player Stats](#use-case-view-own-player-stats)
5. [View Another Player's Stats](#use-case-view-another-players-stats)
6. [View Own Win-Loss Record and Achievements](#use-case-view-own-win-loss-record-and-achievements)
7. [View Another Player's Win-Loss Record and Achievements](#use-case-view-another-players-win-loss-record-and-achievements)
8. [Friends Management](#use-case-friends-management)
9. [Recently Played Games](#use-case-recently-played-games)
10. [Home Page](#use-case-home-page)
11. [Leaderboard Page](#use-case-leaderboard-page)

## Inside Games

12. [Finding A New Match](#use-case-finding-a-new-match)
13. [Joining A New Ongoing Match](#use-case-joining-a-new-ongoing-match)
14. [Reconnecting to An Ongoing Match](#use-case-reconnecting-to-an-ongoing-match)
15. [In-game Chat](#use-case-in-game-chat)

---
<div style="page-break-after: always;"></div>

# Use Case: Login Page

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

# Use Case: Create New Profile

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

# Use Case: Edit Profile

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

# Use Case: View Own Player Stats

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

# Use Case: View Another Player's Stats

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

# Use Case: View Own Win-Loss Record and Achievements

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

# Use Case: View Another Player's Win-Loss Record and Achievements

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

# Use Case: Friends Management

**Iteration:** 1, by Ipshita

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

# Use Case: Recently Played Games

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

# Use Case: Home Page

**Iteration:** 1, by Badhan S

**Primary Actor:** Player (User)

**Goal in-context:** To provide users with an intuitive interface where they can browse and access games, navigate menus, and engage with the platform.

**Preconditions:**

1. The user is logged into the platform
2. The barcode scanner or manual input interface is operational.

**Trigger:** The user opens the platform or logs into their account, landing on the home page.

**Scenarios:**

1. The user arrives on the home page after logging in.
2. The system displays a library of available board games, sorted by categories, popularity, or user preferences.
3. The user can browse through the games and click on one to view details or start a session by pressing the launch button.
4. A sidebar is present, allowing navigation to other menus such as user profile, settings, friends list, and ongoing games.

**Post-Conditions:**

1. The user finds and selects a game, accesses another section via the sidebar, or successfully navigates the platform.
2. The system fails to load game data, the user experiences navigation issues, or certain features are unresponsive.

**Exceptions:**

1. The game library fails to load due to a server error.
2. The user’s session times out, requiring re-authentication.

**Priority:** High

**When Available:** Always, as the central hub of the platform.

**Frequency of Use:** Every time a user logs in or accesses the platform.

**Channel of Actor:** Application Screen

**Secondary Actor:** System (Backend services)

**Channel to Secondary Actor:** API calls for retrieving game data, user preferences, and notifications.

**Open Issues:**

1. Should the home page include a live chat feature for quick interaction with friends?
2. Should users be able to pin favorite games or customize the layout of their home page?

<div style="page-break-after: always;"></div>

# Use Case: Leaderboard Page

**Iteration:** 1 by Jham

**Primary Actor:** Player

**Goal in Context:** The player interacts with the Leaderboard Page UI to view global rankings, check friends’ ranks, see recent opponents, search for specific players, and challenge or add them as friends.

**Preconditions:**

1. Player must have an account that they are logged in
2. The leaderboard is up-to date and functional

**Trigger:** The player selects the leaderboard page from the main menu

**Scenario:**

1. The player selects the Leaderboard Page from the game’s main dashboard.
2. The system displays:
   - Top Global Players - their ranks, current status, and recent matches.
   - Friends Leaderboard showing their rankings.
   - Recently Played, with list of recent opponents.
3. The player can perform the following actions:
   - View Player Profile by clicking on a player’s name to see their rank, recent matches, and current status.
   - Add a Friend by sending a request.
   - Search for Players using a search bar to find and view specific profiles.
   - Challenge a Player by sending a match request if the feature is enabled.
4. The system updates rankings in real-time and reflects any friend request or challenge status.

**Exceptions:**

1. If the leaderboard data is unavailable
2. Player profile not found
3. Friend limit has been reached
4. Challenge Request Declined

**Priority:** High, as leaderboard is an important implementation

**When Available:** First increment.

**Frequency of Use:** Frequent.

**Channel to Actor:** application interface.

**Secondary Actors:**

1. Friends and the history of the recently played users
2. Matchmaking system

**Channels to Secondary Actors:**

1. Leaderboard Database
2. Friend System
3. Matchmaking System

**Open Issues:**

1. How frequent is the refresh rate of the leaderboard?

<div style="page-break-after: always;"></div>

## Use Case: Finding a New Match

**Iteration**: 2

**Last modification**: March 2nd, 2025, Carlos Bernal

**Priority**: Essential; the entire platform is redundant without the capability to find a match for games.

**When available**: ASAP.

**Frequency of use**: Maximal frequency. Multiple times per session.

**Primary actors**: Two end users searching for a match in the same game.

**Channel to actors**: Mainly the library page, and queue indicator, besides the games themselves.

**Secondary actors**: Database, hosting system.

**Channels to secondary actors**: TBD.

**Goal in context**: To find a match for any given game in the platform.

**Preconditions**: The user has:

1. Downloaded the software.
   - Is each game downloaded individually, as with the platforms Steam and Epic Games? Or does this program come with each game included?
2. Signed up for the platform.
   - Whatever that may entail; confirming email address, setting up MFA, etc.
3. Logged in.

**Trigger**: The user decides to queue up for a particular game.

**Scenario:**

1. User navigates to the _Library_\* section.
   - \*Or whatever the "games" page is called.
2. User finds the board game they wish to play.
   - A page browser, and a search bar may be provided, with an image of each board game together with their name for easier identification.
3. User queues up for a game.
4. User receives an indicator that they are queued up on the bottom right of the page.
5. User clicks on the queue indicator.
6. Indicator expands, showing:
   - How long the user has been in the queue for.
   - How many games the user is queued for.
     - Perhaps the user can queue up for multiple games, and enter the first match they find, if queues for a single game are too slow.
   - An option to leave the queue for any queued-up game.
   - An option to collapse the indicator again.
7. Behind the scenes, the server searches for another player queued up for the same game, within the default ELO bounds.
8. Upon finding a match, a pop-up window for the game appears, and the queue indicator turns off\*. Both players are obviously de-queued.
   - There should be an account option to automatically make these game pop-ups full screen.
   - \* Unless we allow the user to queue up for multiple games? In which case the queuer continues searching for matches in the other games.
9. During the first ~10-20s of a game, a "Cancel game" option should be present, which cancels the game with no effect on ELO.
   - Otherwise, a disconnection or an abandon should be considered a resignation, and ELO should be affected accordingly.

**Exceptions:**

1. **The user loses their internet connection during a game queue**:\
   The user is dequeued, and a clear "no wifi" symbol appears until the user reconnects.
2. **The user loses a game due to inactivity/idleness**:\
   This is not inherently wrong, the user has a right to use up their gamer time. But if it's a constant incident, the user should be warned that if it continues happening, their account will be suspended.
   - Perhaps it could depend on the game:
     - If it's a two-player, turn-based game such as Chess, Checkers or Go, this is not considered misbehaviour, as this is a common occurrence within this category.
     - If it's a game with multiple players like Settlers of Catan or Uno, this more severely impacts the experience of every other player and could thus be flagged.
3. **The queue takes too long to find a game, however long that is considered**\*:\
   The ELO range for that queue is relaxed, say by enlarging the ELO bounds by increasingly large quantities.
   - \*Maybe queues longer than 5 minutes?
   - For example:
     - Initially a player looks for players with a maximum ELO difference of 50.
       - If their ELO is 1000, this allows matches against opponents with a minimum of 950 and a maximum of 1050 ELO: [950, 1050].
     - After 5 minutes, the ELO bounds could be relaxed by a further 50 ELO.
       - New range for the 1000 ELO player: [900, 1100]
     - Every minute after that, the range bounds could be relaxed by 100 instead of 50.
       - This would make the following acceptable ELO ranges [800, 1200], [700, 1300], etc.

**Open issues:**

1. Whether we will allow multiple consecutive games.
2. How long after a queue starts should the ELO range be expanded.

<div style="page-break-after: always;"></div>

# Use Case: Joining a New Ongoing Match

This regards joining a match that has already been started by a _different_ group of players.
For reconnecting to a match the main actor was midway through playing, see [Reconnecting to an Ongoing Match](#use-case-reconnecting-to-an-ongoing-match).

**Iteration**: 1.

**Last modification**: March 4th 2025, Carlos Bernal.

**Priority**: Low.

- The initial games being considered for the first iteration of the project are only two player games. Joining ongoing matches will become relevant once games with more than two players are implemented.

**When available**: During the deployment of the first group member games.

**Estimated frequency of use**: Infrequent.

- Most players would probably opt to start a game off fresh rather than jump into an ongoing game.

**Primary actor**: End user without a current game.

**Channel to actor**: Matchmaking page, and queue indicator.

**Secondary actors**: Database, hosting system, players in ongoing matches with open slots, in the same game that the user is looking for, and within appropriate ELO bounds.

**Channels to secondary actors**: In-game gameroom tracker\*.

**Goal in context**: For the end user to join the group of players in the ongoing game.

**Preconditions**: The user has:

1. Downloaded the software.
   - Is each game downloaded individually, as with the platforms Steam and Epic Games? Or does this program come with each game included?
2. Signed up for the platform.
   - Whatever that may entail; confirming email address, setting up MFA, etc.
3. Logged in.

**Trigger**: The user queues up for ongoing games in the selection of games indicated. Meaning the player could look for ongoing games in multiple games, such as _Monopoly_ and _Settlers of Catan_.

**Scenario**

1. The game server begins scanning for ongoing games in the games that the user has indicated.
2. A stick indicator that the server search has began pops up in the user's page, meaning the indicator remainds with them wherever they navigate to in the app.
   - If the user clicks the indicator, it expands, and they see:
     - Settings for their queue, such as:
       - How long they've been searching for,
       - The current ELO range, with options to adjust this, and
       - The games that are accepted.
     - A close button, that would close the user's queue and close the indicator (since there's nothing to indicate anymore).
3. As usual, the acceptable ELO range expands as time drags on; see [Joining an Ongoing Match](#use-case-finding-a-match). This could be handled a couple of ways in group contexts, each with their pros-cons:

- The required ELO range could be enforced on every player in a group before the user in queue joins.
  - This could prove too rigid of a requirement, resulting in excessively long queue times. It could also work; unsure.
- The upper ELO bound could be enforced on the highest-rated player in a group, relaxing requirements on the lower-rated players.
  - This could result in unfair lobbies, where the joining player is significantly better than the lower-rated players.
- The lower ELO bound could be enforced on the lowest-rated player in a group, relaxing requirements for the higher-rated players.
  - This could result in unfair lobbies, where the joining player is significantly worse than the higher-rated players.
- The average or median ELO of all players in a group could be considered, and the game could be joined if this value is within the accepted ELO bounds.
  - Seems like a reasonable approach, particularly with the median.

4. Once an appropriately rated group match is located, with a game the joining player is searching for, the new player could be added to the match, and their indicator closed. The players in that game could be notified that a new player has joined.

**Exceptions:** None at the moment.

**Open issues:**

1. What if a player in the group leaves, and the resulting lobby would be considered too imbalanced?

<div style="page-break-after: always;"></div>

# Use Case: Reconnecting to an Ongoing Match

This concerns reconnecting to a match that the disconnected player was midway through playing, when maybe their laptop shut off or their wifi temporarily disconnected.
For joining matches that are ongoing by _other_ players, not the joining player, see [Joining a New Ongoing Match](#use-case-joining-a-new-ongoing-match).

**Iteration**: 1.

**Last modification**: March 4th 2025, Carlos Bernal.

**Priority**: _Medium_\*.

- Disconnecting from a current game is not the _most_ frequent of occurences, but this feature would improve the user experience and the stability of the platform.

**When available**: During a later stage of development, after basic functionality is installed and potentially after the initial deployment of the platform.

**Estimated frequency of use**: Infrequent/occasional.

- Depends on how many players with poor internet connections are using our platform.

**Primary actor**: End user who got disconnected from their game.

**Channel to actor**: The home page of the application, once they re-login.

**Secondary actors**: Database, hosting system, server, opponent in game the primary actor disconnected from.

**Channels to secondary actors**: In-game gameroom tracker\*.

**Goal in context**: For the disconnected user to rejoin the game as promptly and easily as possible.

**Preconditions**: The user has:

1. Initiated a game on the platform.
2. Disconnected from the game.
   - Whether by losing wifi, turning off their device, closing the application, or any other way.

**Trigger**: The user re-connects to the platform and logs in, and the server is currently still tracking their ongoing game.

**Scenario:** 0. At the instant the user disconnects and prior to them re-joining, their opponent sees some kind of indicator that their opponent has disconnected. A new timer could begin of one minute\* to allow for them to rejoin, after which\*\* the opponent can claim victory.

- \*Subject to change; just an arbitrary value for now.
- \*\*Assuming the in-game time the disconnected player has is greater than the timeout length. If their in-game time runs out first, they also automatically lose the match, and their account could potentially be flagged.

1. Once the disconnected use reconnects to the platform, the server automatically detects that they are participant in an ongoing game
2. A notification could be sent to the newly logged in user (E.g. "Rejoining <GAME_NAME> Match..."), while the server attempts to enter the user back into their game.
3. Upon re-entering the game, they are allowed to take their turn if it is their turn, and all other members of the lobby are notified somehow that the player has reconnected.

**Exceptions:**

1. The server is unable to reconnect the user to their own game.
   - The game would be automatically forfeited\*.
     - \*Unless the game is a correspondence game.

**Open issues:** None at the moment.

<div style="page-break-after: always;"></div>

# Use Case: In-game Chat

**Iteration:** 1, by Riyan

**Primary Actor:** Players

**Goal in Context:** Enable the player to communicate with other players during gameplay through in-game chat.

**Preconditions:**

1. The system is online and accessible.
2. The player is logged into their account.
3. The player is in an active game session

**Trigger:** The player opens the in-game chat interface.

**Scenario:**

1. The player presses a designated button or key to open the in-game chat window.
2. The player types a message in the chat input field.
3. The system sends the message to the game’s chat server.
4. The chat message is displayed to the relevant players in the game session (either to all players or a specific team).
5. The system updates the chat window in real time to show new incoming messages from other players.

**Exceptions:**

1. If the player is disconnected from the server during the chat, the message is not sent, and an error message appears prompting the player to check their connection.
2. If the player enters a message that violates the platform's terms (e.g., inappropriate language), the system may block the message and display a warning or flag it for review.
3. If the chat server experiences downtime, the system displays an error message informing the player to try again later.

**Priority:** High, as in-game communication is crucial for multiplayer gameplay, team coordination, and player interaction

**When Available:** During an active game session.

**Frequency of Use:** Frequent.

**Channel to Actor:** In-game interface (UI), either via chat box, voice chat, or hotkeys

**Secondary Actors:** Chat server, game session participants.

**Channels to Secondary Actors:** Real-time message exchange via server infrastructure.

**Open Issues:**

1. Should the system include an option to mute players or block unwanted messages?
2. How should the system handle spam or excessive messaging (e.g., message flood protection)?
3. Should there be any content filtering (e.g., censoring offensive language) in the chat system?

<div style="page-break-after: always;"></div>
