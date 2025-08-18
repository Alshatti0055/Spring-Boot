get access token for user -> request

```
curl --location 'http://localhost:9090/realms/realm-demo/protocol/openid-connect/token' \
--header 'Content-Type: application/x-www-form-urlencoded' \
--data-urlencode 'client_id=demo' \
--data-urlencode 'grant_type=password' \
--data-urlencode 'username=user@gmail.com' \
--data-urlencode 'password=user1'

```
