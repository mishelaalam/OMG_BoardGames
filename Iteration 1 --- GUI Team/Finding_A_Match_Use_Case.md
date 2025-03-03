# Use Case: Finding a Match 🔍

**Iteration**: 1

**Last modification**: March 2nd, 2025, Carlos Bernal

**Priority**: Essential; the entire platform is redundant without the capability to find a match for games.

**When available**: ASAP.

**Frequency of use**: Maximal frequency. Multiple times per session.

**Primary actor**: End user.

**Channel to actor**: Mainly the library page, and queue indicator, besides the games themselves.

**Secondary actors**: Database, hosting system.

**Channels to secondary actors**: TBD.

**Goal in context**: To find a match for any given game in the platform.

**Preconditions**:
The user has:

- Downloaded the software
  - Is each game downloaded individually, as with the platforms Steam and Epic Games? Or does this program come with each game included?
- Signed up for the platform
  - Whatever that may entail; confirming email address, setting up MFA, etc
- Logged in

**Trigger**: The user decides to queue up for a particular game.

## Scenario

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

### Exceptions:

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

### Open issues:

- Exact implementations.
  - For example:
    - Whether we will allow multiple consecutive games.
    - How long after a queue starts should the ELO range be expanded.
