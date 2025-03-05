## Use Case Descriptions

**Use Case:** Change User Password

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** The system will take a new password inputted by the user and update the existing password information stored in the user authentication database. 

**Preconditions:**
- The user has launched the OmG platform.
- The system is online.

**Trigger:**
The user has requested to change their password.

**Scenario:**
1. The system sends a MFA email to confirm the user is the owner of the profile and is authorized to change the password.
    - The user will be asked to log in with their existing information.
    - If the information inputted by the user does not match their existing information, the system will notify the user that their information does not match and will not continue
    - If the information matches, the system proceeds to the password change input window
2. The system prompts the user to input a new password and checks if the new password matches all password criteria (6 character count minimum).
    - If the input is blank, or is not long enough, the system will flag the invalid input and alert the user to the nature of the error
    - The user must correct the error before the system will proceed
3. The system checks if the new passwords match when entered twice.

**Post conditions:**
1. The system updates the user's password information in their stored profile in the user authentication database. 

**Exceptions:**
1. The new password is not valid.
    - New password is blank
    - New password does not meet the required character minimum.
    - New password is the same as the old password.

**Priority:** Medium
The user must be able to change their password in case of a security issue but no vital personal information is stored in user accounts and the user is still able to access their account with their old password.

**When Available:** 1st iteration

**Frequency of Use:** Low
Only users that request to change their password will use this feature.

**Channel to Actor:**
- User authentication database provides previous password information

**Secondary Actors:** User

**Channel to Secondary Actors:**
- GUI/user interface from the OmG platform

**Open Issues:** N/A

-----

**Use Case:** Change Username

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** The system will take a new username inputted by the user and update the existing username information stored in the user authentication database. 

**Preconditions:**
- The user has launched the OmG platform.
- The system is online.

**Trigger:**
The user has requested to change their username.

**Scenario:**
1. The system prompts the user to input a new username and validates the input.
    - If the username input is blank, the system flags the input and returns an error message to the user
    - If the username already exists in the user authentication database, the system flags the input as invalid and will return an error message
    - If the username meets the requirements, the system continues
2. The system updates the user's username information associated with their account in the user authentication database. 

**Post conditions:**
1. The system updates the user's username information in their stored profile in the user authentication database. 

**Exceptions:**
1. The new username is not valid.
    - New username is blank
    - New username already exists in the user authentication database.
    - New password is the same as the old password.

**Priority:** Low
The username change feature is not necessary to the user experience or security but allows the user to have more personalization over their profile. 

**When Available:** 1st iteration

**Frequency of Use:** Low
Only users that request to change their username will use this feature.

**Channel to Actor:**
- User authentication database provides previous username information

**Secondary Actors:** User

**Channel to Secondary Actors:**
- GUI/user interface from the OmG platform

**Open Issues:** N/A

-----

**Use Case:** View Profile

**Iteration:** 1

**Primary Actor:** User

**Goal in Context:** The user would like to view their account profile, including their game statistics (win/loss, # of games played).

**Preconditions:**
- The user has launched the OmG platform.
- The system is online.

**Trigger:**
The user has logged into the OmG system and clicked the button indicating that they want to view their profile.

**Scenario:**
1. The user logs in to the OmG system.
    - If the username or password does not match the information stored in the user authentication database, they are not allowed to log in
    - If the username and password match, continue
2. The system displays options for the user to view certain information
    - The user can view Game Statistics which includes win/loss, # of games played and what type of game, ranking and leaderboard information
    - The user can view their account information including username and email
    - The user will not be able to view their password
    - The user will have the option to change their username or password
3. The user can log out or continue to the games page to play.

**Post conditions:**
N/A

**Exceptions:**
1. The user does not enter the correct username or password stored in the user authentication database.
    - Username does not match
    - Password does not match
    - Username does not exist

**Priority:** High
This allows the user to view all information associated with their account and gives them access to features such as changing their username or password and game statistics.

**When Available:** 1st iteration

**Frequency of Use:** High
Users will be checking their game statistics and leaderboard rankings as well as account information frequently.

**Channel to Actor:**
- User to GUI/server

**Secondary Actors:** Database

**Channel to Secondary Actors:**
- User interface to database

**Open Issues:** N/A
