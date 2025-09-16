# Test Case 6

## Problem
How to fetch user data from an external API and display it in Java?

## Answer
Call API endpoint

``
https://jsonplaceholder.typicode.com/users/2

``

Then display user information

### Steps to Run

1. Run the application (Java program).

2. Hit the localhost endpoint using Postman. Example:

``
GET localhost:8080/api/user/contact
``

3. The response will fetch data from the external API and return user details.

```
Example Output
{
  "name": "Ervin Howell",
  "website": "anastasia.net",
  "email": "Shanna@melissa.tv",
  "phone": "010-692-6593 x09125"
}
```
![alt text](image.png)