# Use Case Descriptions

These were initially assigned to me, Carlos Bernal, except for the last use case.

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

- Downloaded the software.
  - Is each game downloaded individually, as with the platforms Steam and Epic Games? Or does this program come with each game included?
- Signed up for the platform.
  - Whatever that may entail; confirming email address, setting up MFA, etc.
- Logged in.

**Trigger**: The user decides to queue up for a particular game.

### Scenario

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

### Exceptions

- **The user loses their internet connection during a game queue**:\
  The user is dequeued, and a clear "no wifi" symbol appears until the user reconnects.
- **The user loses a game due to inactivity/idleness**:\
  This is not inherently wrong, the user has a right to use up their gamer time. But if it's a constant incident, the user should be warned that if it continues happening, their account will be suspended.
  - Perhaps it could depend on the game:
    - If it's a two-player, turn-based game such as Chess, Checkers or Go, this is not considered misbehaviour, as this is a common occurrence within this category.
    - If it's a game with multiple players like Settlers of Catan or Uno, this more severely impacts the experience of every other player and could thus be flagged.
- **The queue takes too long to find a game, however long that is considered**\*:\
  The ELO range for that queue is relaxed, say by enlarging the ELO bounds by increasingly large quantities.
  - \*Maybe queues longer than 5 minutes?
  - For example:
    - Initially a player looks for players with a maximum ELO difference of 50.
      - If their ELO is 1000, this allows matches against opponents with a minimum of 950 and a maximum of 1050 ELO: [950, 1050].
    - After 5 minutes, the ELO bounds could be relaxed by a further 50 ELO.
      - New range for the 1000 ELO player: [900, 1100]
    - Every minute after that, the range bounds could be relaxed by 100 instead of 50.
      - This would make the following acceptable ELO ranges [800, 1200], [700, 1300], etc.

### Open issues

- Exact implementations.
  - For example:
    - Whether we will allow multiple consecutive games.
    - How long after a queue starts should the ELO range be expanded.

## Use Case: Joining a New Ongoing Match

This regards joining a match that has already been started by a _different_ group of players.
For reconnecting to a match the main actor was midway through playing, see [Reconnecting to an Ongoing Match](#use-case-reconnecting-to-an-ongoing-match).

**Iteration**: 1.

**Last modification**: March 4th 2025, Carlos Bernal.

**Priority**: _Low_.

- The initial games being considered for the first iteration of the project are only two player games. Joining ongoing matches will become relevant once games with more than two players are implemented.

**When available**: During the deployment of the first group member games.

**Estimated frequency of use**: Infrequent.

- Most players would probably opt to start a game off fresh rather than jump into an ongoing game.

**Primary actor**: End user without a current game.

**Channel to actor**: Matchmaking page, and queue indicator.

**Secondary actors**: Database, hosting system, players in ongoing matches with open slots, in the same game that the user is looking for, and within appropriate ELO bounds.

**Channels to secondary actors**: In-game gameroom tracker\*.

- \*Subject to change.

**Goal in context**: For the end user to join the group of players in the ongoing game.

**Preconditions**: The user has:

- Downloaded the software.
  - Is each game downloaded individually, as with the platforms Steam and Epic Games? Or does this program come with each game included?
- Signed up for the platform.
  - Whatever that may entail; confirming email address, setting up MFA, etc.
- Logged in.

**Trigger**: The user queues up for ongoing games in the selection of games indicated. Meaning the player could look for ongoing games in multiple games, such as _Monopoly_ and _Settlers of Catan_.

### Scenario

1. The game server begins scanning for ongoing games in the games that the user has indicated.
2. A stick indicator that the server search has began pops up in the user's page, meaning the indicator remainds with them wherever they navigate to in the app.
   - If the user clicks the indicator, it expands, and they see:
     - Settings for their queue, such as:
       - How long they've been searching for,
       - The current ELO range, with options to adjust this, and
       - The games that are accepted.
     - A close button, that would close the user's queue and close the indicator (since there's nothing to indicate anymore).
3. As usual, the acceptable ELO range expands as time drags on; see [Joining an Ongoing Match](#use-case-finding-a-match). This could be handled a couple of ways in group contexts, each with their pros-cons:

- The required ELO range could be enforced on _every_ player in a group before the user in queue joins.
  - This could prove too rigid of a requirement, resulting in excessively long queue times. It could also work; unsure.
- The upper ELO bound could be enforced on the highest-rated player in a group, relaxing requirements on the lower-rated players.
  - This could result in unfair lobbies, where the joining player is significantly better than the lower-rated players.
- The lower ELO bound could be enforced on the lowest-rated player in a group, relaxing requirements for the higher-rated players.
  - This could result in unfair lobbies, whre the joining player is significantly worse than the higher-rated players.
- The average or median ELO of all players in a group could be considered, and the game could be joined if this value is within the accepted ELO bounds.
  - Seems like a reasonable approach, particularily with the median.

4. Once an appropriately rated group match is located, with a game the joining player is searching for, the new player could be added to the match, and their indicator closed. The players in that game could be notified that a new player has joined.

### Exceptions

None at the moment.

### Open issues

- What if a player in the group leaves, and the resulting lobby would be considered too imbalanced?

## Use Case: Reconnecting to an Ongoing Match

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

- \*Subject to change.

**Goal in context**: For the disconnected user to rejoin the game as promptly and easily as possible. 

**Preconditions**: The user has:

- Initiated a game on the platform.
- Disconnected from the game.
  - Whether by losing wifi, turning off their device, closing the application, or any other way.

**Trigger**: The user re-connects to the platform and logs in, and the server is currently still tracking their ongoing game.

### Scenario

0. At the instant the user disconnects and prior to them re-joining, their opponent sees some kind of indicator that their opponent has disconnected. A new timer could begin of one minute* to allow for them to rejoin, after which** the opponent can claim victory.
  - *Subject to change; just an arbitrary value for now.
  - **Assuming the in-game time the disconnected player has is greater than the timeout length. If their in-game time runs out first, they also automatically lose the match, and their account could potentially be flagged.
1. Once the disconnected use reconnects to the platform, the server automatically detects that they are participant in an ongoing game
2. A notification could be sent to the newly logged in user (E.g. "Rejoining <GAME_NAME> Match..."), while the server attempts to enter the user back into their game.
3. Upon re-entering the game, they are allowed to take their turn if it is their turn, and all other members of the lobby are notified somehow that the player has reconnected.

### Exceptions

- The server is unable to reconnect the user to their own game.
  - The game would be automatically forfeited*.
    - *Unless the game is a correspondence game.

### Open issues

None at the moment.