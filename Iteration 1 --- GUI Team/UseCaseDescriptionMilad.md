# Use Case: Login Page
### Iteration: 1
### Primary Actor: Player
### Goal in Context: Allow a registered player to access their account.

### Preconditions:
* The system is online and accessible.
* The user has a registered account or an option to create one.
### Trigger:
* The player navigates to the login screen and enters their credentials.
### Scenario:
1. The player enters their username and password.
2. The system verifies the credentials with the authentication database.
3. If valid, the system grants access and loads the player's profile.
4. The system redirects the player to the main dashboard.
5. If the player does not have an account, they can select "Register" to create a new account.
### Exceptions:
1. If the credentials are incorrect, the system displays an error message and allows retrying.
2. If the authentication server is down, an error message is shown, and the user is prompted to try again later.
3. If the player does not have an account, the system redirects them to the Registration Page to create an account.
### Priority: High, as logging in is required to access the game platform.
### When Available: First increment.
### Frequency of Use: Frequent.
### Channel to Actor: application interface.
### Secondary Actors: Authentication database.
### Channels to Secondary Actors: Secure API request to verify credentials.
### Open Issues:
* Should the system prompt users with a "Forgot Username or Password?" option after multiple failed login attempts?
* How should the system handle failed login attempts? (Should there be a limit before temporary lockout?)