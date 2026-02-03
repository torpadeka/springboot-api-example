### Running the Project

First, you need to supply your own GenAI API key inside a file `secrets.properties`. Make sure its in this path `src/main/resources/secrets.properties`. You can refer to the `secrets.properties.example` file to see how the API key is supplied.

Then, simply run this command:

```
mvn spring-boot:run
```

### Example API Request (with cURL)

Here is an example cURL command to make a simple request to the `/joke` endpoint:

```
curl "http://localhost:8080/joke?conversationId=1&name=Darren&topic=JJK&voice=Narrator"
```