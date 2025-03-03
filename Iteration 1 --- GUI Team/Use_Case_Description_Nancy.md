# Use Case: Create New Profile

### Iteration: 1

### Primary Actor: User (Player)

### Goal in Context: User successfully creates a new profile to access the Online Multiplayer Board Game (OMG) platform.

### Preconditions:
- The user has launched the OMG platform.
- The user is on the login/signup screen.
- The system is connected to the backend services.

### Trigger: 
- The user selects the "Create New Profile" option.

### Scenario:
1. The system displays a profile creation form with fields for username, password, email (optional), and avatar selection.
2. The user enters the required information and submits the form.
3. The system validates the input:
    - Ensures the username is unique.
    - Ensures the password meets security requirements.
    - Checks for any invalid input.
4. If validation passes, the system creates a new user profile.
5. The system confirms successful profile creation and redirects the user to the dashboard.

### Post conditions:
1. A new user profile is created and stored in the system.
2. The user is redirected to the main dashboard.

### Exceptions:
1. Username is already taken:
    - The system prompts the user to choose a different username.
2. Weak password entered:
    - The system prompts the user to enter a stronger password.
3. Network or server issue occurs:
    - The system displays an error message and prompts the user to try again later.

### Priority: 
- High: because profile creation is essential for accessing the platform and engaging with its core features.

### When Available: 
- During user registration

### Frequency of Use: 
- Every new user registration

### Channel to Actor: 
- GUI, Application interface.

### Secondary Actors:
- Authentication system.

### Channel to Secondary Actors: 
- Secure API requests for email verification

### Open Issues: 
- None.

