# Weather Information Service

This is a simple Spring Boot application that provides weather information for a given city.

## Features

- Get current weather information for a city.
- Provides latitude, longitude, temperature, wind speed, and humidity.

## Getting Started

### Prerequisites

- Java 21 or higher
- Maven
- A WeatherAPI.com account to get an API key.

### Configuration

1.  Open the `src/main/resources/application.properties` file.
2.  Set the `app.weather.api.token` property with your WeatherAPI.com API key.

    ```properties
    app.weather.api.token=YOUR_WEATHER_API_TOKEN
    ```

### Running the Application

You can run the application using the following Maven command:

```bash
mvn spring-boot:run
```

The application will start on port 8080.

## Usage

### Get Weather Information

To get the weather information for a city, make a GET request to the following endpoint:

```
GET /api/weather?city=<city_name>
```

#### Parameters

- `city` (required): The name of the city for which you want to get the weather information.

#### Example Request

```bash
curl http://localhost:8080/api/weather?city=London
```

#### Example Response

```json
{
    "latitude": 51.52,
    "longitude": -0.11,
    "temperature": 10.0,
    "wind": 15.0,
    "humidity": 76
}
```
