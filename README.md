# Weather Temperature Service 

## Description
➜ This application returns the current temperature in a given city, along with a corresponding temperature category (e.g. Cold, 
Warm, Hot). It uses [Open-Meteo API](https://open-meteo.com) to fetch data. The output is returned in JSON format.

➜ The project is built using Java 21, Spring Boot, WebClient (for API communication) and AWS Lambda for serverless 
deployment. 

## Key Design Decisions
➜ __AWS Lambda__ was used to enable scalability (both up and down) and low cost.

➜ __WebClient for API calls__ 

It is the modern Spring standard for web requests. It __reduces boilerplate code__ in comparison to 
deprecated RestTemplate and offers support for both __synchronous and asynchronous operations__. Although it may seem like 
overkill for a single API call, using WebClient makes the application more __flexible__. It also makes it easier to __scale__ in 
the future, for example, when adding multiple data sources or migrating to __AWS EC2__.

❗Since AWS Lambda freezes the execution immediately after the function terminates, I used `.block()` at the `requestHandler()` 
level. This ensures the stream is fully processed and the weather data is retrieved, preventing the return of an empty JSON.

➜ __Data Transfer Objects (DTO)__

I used DTO to separate the Open-Meteo API data structure from the response returned to the user. This ensures that if 
the weather provider changes, the application output will remain consistent. It also keeps the code clean by only exposing the 
necessary information.

➜ __Organized Structure__

I divided the code into clear parts: `WeatherService`, `WeatherClient`, `TemperatureCategory`, and `LambdaHandler`, with one specific 
job to do, which makes the whole project easier to understand, test, or fix. The business logic in `WeatherService` 
was also broken down into small methods to make it easy to follow for anyone reading the code.

---
## Unit Test

➜ My proposal of how the solution could be unit tested without calling the real API would be based on providing predefined data, e.g.:
```Java
String city = "Wroclaw";
double temperature = 24.5;
String category = "Warm";
```
then use Mockito to mock dependencies (`WeatherClient`, `TemperatureCategory`) and use DTOs. As a result, I would verify 
whether actual output matches the expected results.

---
## How to run
To access the __Weather Temperature Service__, use the Lambda Function URL:
[https://ea57tfdrvmwlarttqdxgupwx5e0ryyyy.lambda-url.eu-north-1.on.aws](https://ea57tfdrvmwlarttqdxgupwx5e0ryyyy.lambda-url.eu-north-1.on.aws)

### How to use
To invoke the function and get a result from Weather Temperature Service, use the **GET** method with the following path:  
`/weather/{city}`

![Example of GET

### Example: method with parameter](doc/Task3/ResultCity1.jpg)