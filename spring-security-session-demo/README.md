# Spring Security Session demo

<details>
<summary><h3>Run MySQL via docker</h3></summary>

```bash
cd docker 

docker compose up -d
```

</details>



<details>
<summary><h3>Test admin</h3></summary>

#### Login as admin
```http request
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin"
}
```

#### Test get all users
```http request
GET http://localhost:8080/api/v1/users/get-all
```

#### Test secured endpoint
```http request
GET http://localhost:8080/api/v1/users/secured
```

#### Log out
```http request
POST http://localhost:8080/api/auth/logout
```

</details>



<details>
<summary><h3>Test custom user</h3></summary>

#### Create user
```http request
POST http://localhost:8080/api/v1/users/create
Content-Type: application/json

{
  "username": "test",
  "password": "test"
}
```

#### Login as user
```http request
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "username": "test",
  "password": "test"
}
```

#### Test get user by id
```http request
GET http://localhost:8080/api/v1/users/get/2
```

#### Log out
```http request
POST http://localhost:8080/api/auth/logout
```

</details>


