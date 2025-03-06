## Use Case Descriptions

**Use Case:** Change User Password

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** The system will take a new password inputted by the user and update the existing password information stored in the user authentication database. 

**Preconditions:**
- The user has launched the OmG platform.
- The system is online.
- The user is logged in.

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
- The user is logged in.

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

**Use Case:** Send Password Reset Email

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** The user would like a password reset email sent to the email associated with their account 

**Preconditions:**
- The user has launched the OmG platform.
- The system is online.

**Trigger:**
The user has logged into the OmG system and clicked the button indicating that they have forgotten their password.

**Scenario:**
1. The user fails to log into their account on the OmG platform
    - An option for 'forgot password' will be available for the user to click after a failed attempt
2. The system prompts the user to enter the email associated with their account username
    - If the username does not exist in the database, the system will return an error for invalid input
    - If the email does not match the one stored in the user profile, the system will return an error for invalid input
    - If the username and email entered match, continue
3. The system prompts an external email database to send a standard email message with a one time link for the user to reset their password.
4. The user is prompted to enter a new password.
    - If the password entered is blank, the system returns an invalid input error
    - If the password entered is less than 6 characters, the system returns an invalid input error
5. The system checks if the new passwords match when entered twice.
    - If passwords do not match, the system returns an invalid input error
    - If passwords match, continue
6. The password entered by the user is updated to the user's profile in the user authentication database and the user is prompted to log in with the new credentials.

**Post conditions:**
N/A

**Exceptions:**
1. The user does not enter the correct username or email stored in the user authentication database.
    - Username does not match
    - Username does not exist
    - Email does not match
    - Email does not exist
2. The new password is not valid.
    - New password is blank
    - New password does not meet the required character minimum.

**Priority:** High
This allows the user to reset their password if they have forgotten it. This is necessary to allow the user to log in and have game data stored to the correct user profile.

**When Available:** 1st iteration

**Frequency of Use:** Low
Users who prompt the system for this feature when they have forgotten their password will use it.

**Channel to Actor:**
- Email database to system

**Secondary Actors:** Database

**Channel to Secondary Actors:**
- User interface to database

**Open Issues:** N/A
