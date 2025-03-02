\# Use Case: Leaderboard Page  
\#\#\# Iteration: 1  
\#\#\# Primary Actor: Player  
\#\#\# Goal in Context: The player interacts with the Leaderboard Page UI to view global rankings, check friends’ ranks, see recent opponents, search for specific players, and challenge or add them as friends.

\#\#\# Preconditions:  
\* Player must have an account that they are logged in  
\* The leaderboard is up to date and functional  
\#\#\# Trigger:  
\* The player selects the leaderboard page from the main menu  
\#\#\# Scenario:

1. The player selects the Leaderboard Page from the game’s main dashboard.  
2. The system displays:  
* Top Global Players with their ranks, current status, and recent matches.  
* Friends Leaderboard showing rankings among friends.  
* Recently Played With list of recent opponents.  
3. The player can perform the following actions:  
* View Player Profile by clicking on a player’s name to see their rank, recent matches, and current status.  
* Add a Friend by sending a request from any tab.  
* Search for Players using a search bar to find and view specific profiles.  
* Challenge a Player by sending a match request if the feature is enabled.  
4. The system updates rankings in real-time and reflects any friend request or challenge status.

\#\#\# Exceptions:

1. If the leaderboard data is unavailable  
2. Player profile not found  
3. Friend limit has been reached  
4. Challenge Request Declined

\#\#\# Priority: High, as leaderboard is an important implementation  
\#\#\# When Available: First increment.  
\#\#\# Frequency of Use: Frequent.  
\#\#\# Channel to Actor: application interface.  
\#\#\# Secondary Actors: 

* Friends and the history of the recently played users  
* Matchmaking system

\#\#\# Channels to Secondary Actors: 

* Leaderboard Database  
* Friend System  
* Matchmaking System

\#\#\# Open Issues:

* How frequent is the refresh rate of the leaderboard

