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

![Example of GET method with parameter](doc/Task3/ResultCity1.jpg)

---

## Design Reflection

### ✅How my current design supports adding a new API provider:

1. My current design separates the logic into controller, services, and API clients.
2. There is a clear separation of JSON fields within the DTOs.
3. Because the final result passed to the `WeatherController` lives in a dedicated DTO (`TemperatureResponseDTO`) which is not 
coupled with the raw API response, the `WeatherController` would not need to be updated even if the API provider changes.

### ❌How the current design limits these changes:
My design is currently tightly coupled with the OpenWeatherAPI. If I wanted to switch providers, I would need to modify my 
code in at least three places:
1. Create new bean in `WebClientConfiguration`.
2. Modify URL in the `WeatherClient` __or__ make new `WeatherClient`.
3. __In the latter case__, update new `WeatherClient` reference in the `getCurrentTemperatureAndAssessCategory()` method of 
   `WeatherService`.

In a worst-case scenario, if a new API uses different JSON nesting or field names, I would also need to:

4. Create new DTO. 
5. Manually map it to variable `double temperature` in the `getCurrentTemperatureAndAssessCategory()` method.

### 🔍What I would improve

1. I would introduce an __interface__ to make the code more flexible. It would allow me to add new weather providers without having to rewrite code or risk breaking the 
   core logic when switching between API providers.
2. I would implement more __unit tests__ to check if all methods are working correctly, for example, to verify if temperature 
   ranges are assigned to the right categories (*edit: I have already provided a test for this*). I would also add __integration 
   tests__ to ensure everything works together as a whole.
3. Currently, the application identifies cities only by their names, which leads to issues when multiple cities share the same 
   name. This makes the results less predictable. To improve this, I would include country names or zip codes to the query.
4. To make the city validation mentioned above more user-friendly, I would move away from a pure JSON response to a 
   lightweight frontend based on Thymeleaf (*I have verified that AWS Lambda supports Thymeleaf*). A simple template with input 
   fields would be much more intuitive than manually editing parameters in the URL for the user.
