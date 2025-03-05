## Use Case: Create User Account
**Use Case:** Create User Account

**Iteration:** 1

**Primary Actor:** System

**Goal in Context:** The system will use inputted user data (username, email, password) 
to validate and create a new account, storing it in the user authentication database.

**Preconditions:**
- The user has launched the 0mG platform.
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
1. Username already exists.
2. Invalid email.
   - Email already exists.
3. Password is not at least 6 characters long.
4. Network or server issue:
    - The system is unable to access the user authentication database.
    - Secure API requests fail.

**Priority:** High
- Ensuring the system is able to create an account and validate account information
through the user authentication database is essential in creating a new profile 
and accessing the 0mG platform.
  - Allows users to interact and engage with fundamental program features.

**When Available:** 1st Iteration.

**Frequency of Use:** High
- Will always be used by new users.

**Channel to Actor:** 
- Secure API requests for authentication.

**Secondary Actors:** User

**Channel to Secondary Actors:**
- Application interfaces and GUI in the 0mG platform.

**Open Issues:** N/A