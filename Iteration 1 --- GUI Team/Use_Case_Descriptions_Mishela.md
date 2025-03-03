# Use Case Descriptions
1.[View Own Player Stats](#use-case-view-own-player-stats)
2.[View Another Player's Stats](#use-case-view-another-players-stats)
3.[View Own Win-Loss Record and Achievements](#use-case-view-own-win-loss-record-and-achievements)
4.[View Another Player's Win-Loss Record and Achievements](#use-case-view-another-players-win-loss-record-and-achievements)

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