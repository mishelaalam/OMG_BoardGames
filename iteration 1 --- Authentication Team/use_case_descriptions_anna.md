## Use Case: Create User Account
**Use Case:** Create User Account

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** The system will use inputted user data (username, email, password) 
to validate and create a new account, storing it in the user authentication database.

**Preconditions:**
- The user has launched the OMG platform.
- The system is online.

**Trigger:** 
- The user has requested to create a new account.

**Scenario:**
1. The system checks if the inputted username exists by searching the user authentication database.
2. The system checks if the inputted email exists by searching the user authentication database.
3. The system validates the inputted password by verifying it is at least 6 characters long.

**Post Conditions:**
1. The system proceeds to authenticate the user.
2. The user's account information (username, email, and password) are stored in the user authentication database.

**Exceptions:**
1. Username is invalid.
    - Username is an empty field.
    - Username already exists.
2. Email is invalid.
   - Email is an empty field.
   - Email already exists.
   - Email is not from a verified email provider.
3. Password is invalid.
    - Password is an empty field.
    - Password is not at least 6 characters long.
4. Network or server issue:
    - The system is unable to access the user authentication database.
    - Secure API requests fail.

**Priority:** High
- Ensuring the system is able to create an account and validate account information
through the user authentication database is essential in creating a new profile 
and accessing the OMG platform.
  - Allows users to interact and engage with fundamental program features.

**When Available:** 1st Increment.

**Frequency of Use:** High
- Will always be used by new users.

**Channel to Actor:** 
- Secure API requests for authentication.

**Secondary Actors:**
1. User
2. User Authentication Database

**Channel to Secondary Actors:**
1. Application interfaces and GUI in the OMG platform.
2. Secure API requests.

**Open Issues:** N/A

---

## Use Case: Validate Password
**Use Case:** Validate Password

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** The system will use an inputted password during account
creation, validating the password in the user authentication database.

**Preconditions:**
- The user has launched the OMG platform.
- The user has inputted a password for account creation.
- The system is online.

**Trigger:**
- The user has inputted a password for their account in the password field.

**Scenario:**
1. The system checks if the password is at least 6 characters long.
   - If it isn't, flag the entry as invalid and notify the user through the interface.
   - If it is, proceed to step 2.
2. If the password is at least 6 characters long, flag the entry as valid.

**Post Conditions:**
1. The system proceeds to authenticate the user.
2. The user's account information (username, email, and password) are stored in the user authentication database.

**Exceptions:**
1. Password is invalid.
   - Password is an empty field.
   - Password is not at least 6 characters long.
2. Network or server issue:
   - The system is unable to access the user authentication database.
   - Secure API requests fail.

**Priority:** High
- Ensuring the system is able to validate the inputted password is a fundamental
  step in account creation, and allows users to access core platform features.

**When Available:** 1st Increment.

**Frequency of Use:** High
- Will always be used by new users.

**Channel to Actor:**
- Secure API requests for authentication.

**Secondary Actors:** User

**Channel to Secondary Actors:**
- Application interfaces and GUI in the OMG platform.

**Open Issues:** N/A

---

## Use Case: Empty Entry Warning
**Use Case:** Empty Entry Warning

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** The system will give a warning that either the inputted username,
email, or password field is empty.

**Preconditions:**
- The user has launched the OMG platform.
- The system is online.

**Trigger:**
- The user has attempted to create an account with empty entries for username, email, or password.

**Scenario:**
1. The system checks if the inputted username is an empty field.
   - If it is, flag the entry as invalid and notify the user through the interface.
   - If it isn't, proceed to step 2.
2. The system checks if the inputted email is an empty field.
   - If it is, flag the entry as invalid and notify the user through the interface.
   - If it isn't, proceed to step 3.
3. The system checks if the inputted password is an empty field.
   - If it is, flag the entry as invalid and notify the user through the interface.
   - If it isn't, proceed to step 4.
4. User has inputted data for each field, proceed to checking if user information already
exists in the user authentication database.

**Post Conditions:**
1. The system checks if the username and email already exist in the user authentication database.
2. The system proceeds to authenticate the user.
3. The user's account information (username, email, and password) are stored in the user authentication database.

**Exceptions:**
1. Username is invalid.
   - Username is an empty field.
2. Email is invalid.
   - Email is an empty field.
3. Password is invalid.
   - Password is an empty field.
4. Network or server issue:
   - Inputted user data is not passed to the system from the interface.
   - Secure API requests fail.

**Priority:** High
- Checking for empty entries in the username, email, and password field is necessary for
error prevention in the account creation system.
- Prevents the system from attempting to find empty entries in the user authentication database.

**When Available:** 1st Increment.

**Frequency of Use:** High
- Checking for empty entries will always be used during account creation.

**Channel to Actor:**
- Secure API requests for authentication.

**Secondary Actors:** N/A

**Channel to Secondary Actors:** N/A

**Open Issues:** N/A

---

## Use Case: Check User Information Exists
**Use Case:** Check User Information Exists

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** The system will use an inputted username and email during account
creation, checking if they already exist in the user authentication database.

**Preconditions:**
- The user has launched the OMG platform.
- The system is online.

**Trigger:**
- The user has inputted a valid username, email, and password for account creation.

**Scenario:**
1. The system checks if the inputted username already exists in the user authentication database.
   - If the username is not unique, flags the entry as invalid and notifies the user through the interface.
   - If it is, proceed to step 2.
2. The system checks if the inputted email is from a valid email provider.
   - If it isn't, flag the entry as invalid and notify the user through the interface.
   - If it is, proceed to step 3.
3. The system checks if the inputted email already exists in the user authentication database.
   - If the email is not unique, flags the entry as invalid and notifies the user through the interface.
   - If it is, proceed to step 4.
4. If the username and email are unique (and the email is from a verified email provider), 
flag the entry as valid.

**Post Conditions:**
1. The system proceeds to authenticate the user.
2. The user's account information (username, email, and password) are stored in the user authentication database.

**Exceptions:**
1. Username is invalid.
   - Username is an empty field.
   - Username already exists.
2. Email is invalid.
   - Email is an empty field.
   - Email already exists.
   - Email is not from a verified email provider.
3. Network or server issue:
   - The system is unable to access the user authentication database.
   - Secure API requests fail.

**Priority:** High
- Ensuring the system is able to validate the inputted username and email by verifying they
have not been used in an existing account is necessary for error prevention, preserving
uniqueness between accounts, and acts as a fundamental step in account creation. 
  - Allows users to access core platform features.
  - Allows each account to have a single identity related to their username and email.

**When Available:** 1st Increment.

**Frequency of Use:** High
- Will always be used by new users.
- Will be used when changing usernames or emails.

**Channel to Actor:**
- Secure API requests for authentication.

**Secondary Actors:**
1. User
2. User Authentication Database

**Channel to Secondary Actors:**
1. Application interfaces and GUI in the OMG platform.
2. Secure API requests.

**Open Issues:** N/A

---

## Use Case: Check Username Exists
**Use Case:** Check Username Exists

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** The system will use an inputted username during account 
creation, checking if the username already exists in the user authentication database.

**Preconditions:**
- The user has launched the OMG platform.
- The system is online.

**Trigger:**
- The user has inputted a username for account creation in the username field.

**Scenario:**
1. The system checks if the username already exists in the user authentication database.
    - If the username is not unique, flags the entry as invalid and notifies the user through the interface.
    - If it is, proceed to step 2.
2. If the username is unique and non-empty, flag the entry as valid.

**Post Conditions:**
1. The system validates the user's email and password.
2. The system proceeds to authenticate the user.
3. The user's account information (username, email, and password) are stored in the user authentication database.

**Exceptions:**
1. Username is invalid.
    - Username is an empty field.
    - Username already exists in the user authentication database.
2. Network or server issue:
    - The system is unable to access the user authentication database.
    - Secure API requests fail.

**Priority:** High
- Ensuring the system is able to verify that the inputted username is unique is a fundamental
step in account creation, and allows users to access core platform features.

**When Available:** 1st Increment.

**Frequency of Use:** High
- Will always be used by new users.

**Channel to Actor:**
- Secure API requests for authentication.

**Secondary Actors:**
1. User
2. User Authentication Database

**Channel to Secondary Actors:**
1. Application interfaces and GUI in the OMG platform.
2. Secure API requests.

**Open Issues:** N/A

---

## Use Case: Check Email Exists
**Use Case:** Check Email Exists

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** The system will use an inputted email during account
creation, checking if the email already exists in the user authentication database.

**Preconditions:**
- The user has launched the OMG platform.
- The system is online.

**Trigger:**
- The user has inputted an email for account creation in the email field.

**Scenario:**
1. The system checks if the email is from a valid email provider.
    - If it isn't, flag the entry as invalid and notify the user through the interface.
    - If it is, proceed to step 2.
2. The system checks if the email already exists in the user authentication database.
    - If the email is not unique, flags the entry as invalid and notifies the user through the interface.
    - If it is, proceed to step 3.
3. If the email is unique, from an authorized email provider, and non-empty, flag the entry as valid.

**Post Conditions:**
1. The system validates the user's password.
2. The system proceeds to authenticate the user.
3. The user's account information (username, email, and password) are stored in the user authentication database.

**Exceptions:**
1. Email is invalid.
    - Email is an empty field.
    - Email already exists in the user authentication database.
    - Email is not from a verified email provider.
2. Network or server issue:
    - The system is unable to access the user authentication database.
    - Secure API requests fail.

**Priority:** High
- Ensuring the system is able to verify that the inputted email is unique is a fundamental
  step in account creation, and allows users to access core platform features.

**When Available:** 1st Increment.

**Frequency of Use:** High
- Will always be used by new users.

**Channel to Actor:**
- Secure API requests for authentication.

**Secondary Actors:**
1. User
2. User Authentication Database

**Channel to Secondary Actors:**
1. Application interfaces and GUI in the OMG platform.
2. Secure API requests.

**Open Issues:** N/A

---

## Use Case: Authenticate User
**Use Case:** Authenticate User

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** The system will use inputted user data (username, email, password)
to authenticate an account.

**Preconditions:**
- The system is online.

**Trigger:**
- A request to authenticate an account has been received.
  - From incorrectly inputting a password three times.
  - After account creation.

**Scenario:**
1. The system retrieves user account data from the user authentication database.
    - Includes username, password, and email.

**Post Conditions:**
1. The system proceeds with an authentication method:
    - Send a one-time password for two-factor authentication.
    - Verify one-time password.
    - Email notification.

**Exceptions:**
1. Network or server issue:
    - The system is unable to access the user authentication database.
    - Secure API requests fail.

**Priority:** High
- Ensuring the system is able to authenticate an account and validate account information
  through the user authentication database is essential in securing account data.

**When Available:** 1st Increment.

**Frequency of Use:** High
- Will frequently be used to authenticate user account data.

**Channel to Actor:**
- Secure API requests for authentication.

**Secondary Actors:** User Authentication Database

**Channel to Secondary Actors:**
- Secure API requests.

**Open Issues:** N/A

---

## Use Case: Send OTP for 2FA
**Use Case:** Send OTP for 2FA

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** The system will send a one-time password to the user for two-factor 
authentication.

**Preconditions:**
- The system is online.
- The account email to authenticate has been given.

**Trigger:**
- The system is requested to authenticate an account.
   - From incorrectly inputting a password three times.
   - After account creation.

**Scenario:**
1. The system generates a one-time password using cryptographic algorithms involving 
a secret seed and time-sensitive variable.
   - This is combined and hashed to generate a unique password, which cannot be easily
predicted.
2. The system uses the given account email to send the user the OTP through a verified email service.

**Post Conditions:**
1. The system verifies the OTP inputted by the user into the system.

**Exceptions:**
1. Network or server issue:
   - The system is unable to access the user authentication database.
   - Secure API requests fail.
2. The cryptographic algorithm for generating an OTP does not function correctly.
3. A user email has not been received, so the OTP cannot be sent to the user through a
verified email service.
4. The email service provider is unable to send the email with the OTP to the user.

**Priority:** High
- Ensuring the system is able to generate a one-time password and email this password
to a user is fundamental in the two-factor authentication process of the system.
  - Without it, there are no alternatives to accurately authenticate a user and verify
their identity.

**When Available:** 1st Increment.

**Frequency of Use:** High
- Will frequently be used to authenticate user account data.

**Channel to Actor:**
- Secure API requests for authentication.

**Secondary Actors:** Email Service.

**Channel to Secondary Actors:**
- System connects to an email service provider using a server-side script to 
send an email with the OTP password.

**Open Issues:** N/A

---

## Use Case: Verify OTP
**Use Case:** Verify OTP

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** The system will verify the OTP inputted by the user.

**Preconditions:**
- The system is online.
- A request to authenticate an account has been received.
- The user has received their OTP via email.

**Trigger:**
- The user has inputted their OTP into the appropriate field in the interface.

**Scenario:**
1. The system compares the inputted one-time password to the unique, generated one-time
password.
   - If the codes match, the entry is valid; notify the user that authentication is successful.
   - If the codes do not match, the entry is invalid; notify the user that the inputted code is incorrect.

**Post Conditions:**
1. Notify the user if authentication was successful or not.

**Exceptions:**
1. Network or server issue:
   - The system is unable to access the user authentication database.
   - Secure API requests fail.
2. The cryptographic algorithm for generating an OTP does not function correctly.
3. A user email has not been received, so the OTP cannot be sent to the user through a
   verified email service.
4. The email service provider is unable to send the email with the OTP to the user.
5. The user inputs the OTP incorrectly.

**Priority:** High
- Verifying the one-time password inputted by the user is a fundamental step in 
authentication and verifying user identity.
   - The system must be able to verify that the user has received the OTP and compare
it to the generated OTP.

**When Available:** 1st Increment.

**Frequency of Use:** High
- Will frequently be used to authenticate user account data.

**Channel to Actor:**
- Secure API requests for authentication.

**Secondary Actors:** User

**Channel to Secondary Actors:**
- Application interfaces and GUI in the OMG platform.

**Open Issues:** N/A

---

## Use Case: Send Email Notification After 3 Failed Login Attempts
**Use Case:** Send Email Notification After 3 Failed Login Attempts

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** After a user has incorrectly inputted a password during login
three times, the system will send an email notification to the email linked to the account.

**Preconditions:**
- The system is online.
- The user has launched the OMG platform.
- The user is on the login page.
- The user has inputted a valid username in the username field.

**Trigger:**
- The user has inputted three incorrect password entries, and a request to 
authenticate an account has been received.

**Scenario:**
1. The system tracks the number of incorrect password entries the user has inputted.
2. If the number of incorrect password entries exceeds three, access the corresponding
email for the account in the user authentication database.
3. Email the account holder through an email service provider that an attempted login has taken place.

**Post Conditions:** N/A

**Exceptions:**
1. Network or server issue:
   - The system is unable to access the user authentication database.
   - Secure API requests fail.
2. The email service provider is unable to email the account holder.

**Priority:** High
- Emailing account holders when an attempted login has taken place is essential to
securing accounts and preventing theft. 
  - This is a key security measure that validates if an attempted login was made by the
account holder, allowing for enhanced monitoring of user accounts and protecting account data.

**When Available:** 1st Increment.

**Frequency of Use:** Medium
- Will be used whenever an attempted login resulted in three incorrect password entries.

**Channel to Actor:**
- Secure API requests for authentication.

**Secondary Actors:** Email Service

**Channel to Secondary Actors:**
- System connects to an email service provider using a server-side script to
  send an email warning the account holder of three failed login attempts.

**Open Issues:** N/A

---

## Use Case: Handle Forgotten Password
**Use Case:** Handle Forgotten Password

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** If a user has dictated that they've forgotten their password,
the system will use their username and corresponding email address to send 
a password reset email.

**Preconditions:**
- The system is online.
- The user has launched the OMG platform.
- The user is on the login page.
- The user has inputted a valid username in the username field.
- The user has pressed the "Forgot Password" Button.

**Trigger:**
- The user has pressed the "Forgot Password" Button.

**Scenario:**
1. The system retrieves the corresponding user email using the inputted username through the user authentication database.
2. Email the account holder through an email service provider, redirecting the recipient to an additional page
specifically for resetting passwords.

**Post Conditions:**
1. The user enters a new password to link to their account.
2. The system overwrites the previously stored password associated with the user's account in the 
user authentication database with the newly inputted password.

**Exceptions:**
1. Network or server issue:
   - The system is unable to access the user authentication database.
   - Secure API requests fail.
2. The email service provider is unable to email the account holder.

**Priority:** Moderate
- Handling forgotten passwords is a specific scenario that won't be used by users very often.

**When Available:** 1st Increment.

**Frequency of Use:** Medium
- Will be used whenever a user specifies that they've forgotten their password

**Channel to Actor:**
- Secure API requests for authentication.

**Secondary Actors:** 
1. Email Service
2. User

**Channel to Secondary Actors:**
1. System connects to an email service provider using a server-side script to
send an email warning the account holder of three failed login attempts.
2. Application interfaces and GUI in the OMG platform.

**Open Issues:** N/A