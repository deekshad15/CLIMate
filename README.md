# CLIMate

CLIMate is a Java command-line app that checks current weather, recommends what to wear, and shows a seven-day forecast for a city.

## The Problem

Weather apps show conditions, but deciding what to wear still takes a little interpretation. CLIMate aims to turn the current temperature, how it feels, precipitation, and wind into a quick, practical clothing suggestion before you head outside.

## How It Works

Enter a city in the terminal. CLIMate looks up its coordinates with the Open-Meteo Geocoding API, requests current conditions and seven days of daily highs, lows, and weather codes from the Open-Meteo Forecast API, parses the JSON response with Gson, and prints the weather, a clothing recommendation, and the forecast. The prompt repeats so you can check more cities; type `exit` or `quit` to finish.

![CLIMate system diagram](CLIMate%20Diagram.png)

## Tech Stack

- **Language/runtime:** Java 21
- **Build tool:** Apache Maven
- **HTTP:** Java `HttpClient`
- **JSON parsing:** Gson 2.15.0
- **User input:** Java `Scanner`
- **External services:** Open-Meteo Geocoding API and Forecast API (no API key required)
- **Data storage:** None. Weather responses are held in memory while the app runs; no user data or preferences are saved.

## Setup and Run

### Requirements

- Git
- Java Development Kit (JDK) 21 or newer
- Apache Maven 3.9 or newer
- Internet access for Maven to download dependencies and for the app to query Open-Meteo

### Steps

1. Clone the repository and enter its directory:

   ```bash
   git clone https://github.com/deekshad15/CLIMate.git
   cd CLIMate
   ```

2. Compile the project and download its Maven dependencies:

   ```bash
   mvn compile
   ```

3. Start the interactive application:

   ```bash
   mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.mainClass=Main
   ```

4. Enter a city when prompted. Type `exit` or `quit` to stop.

### Example

Weather values change with location and time. This example shows the output format:

```text
========================================
          Welcome to CLIMate
 Get current weather and outfit advice
 Type 'exit' at any time to quit.
========================================

City: Chicago

----------------------------------------
 Weather for Chicago
----------------------------------------
  Temperature:      39.5 °F
  Feels like:       34.1 °F
  Conditions:       Overcast
  Wind speed:       5.2 mph
  Precipitation:    0.0 mm

  What to wear
  Wear a warm coat and layers.

  7-Day Forecast (High / Low)
  Sat, Nov 28  42.0 / 31.0 °F  Overcast
  Sun, Nov 29  45.0 / 33.0 °F  Mainly clear
  Mon, Nov 30  48.0 / 36.0 °F  Partly cloudy
  Tue, Dec 1   51.0 / 39.0 °F  Overcast
  Wed, Dec 2   47.0 / 35.0 °F  Slight rain
  Thu, Dec 3   43.0 / 32.0 °F  Partly cloudy
  Fri, Dec 4   40.0 / 29.0 °F  Clear sky
----------------------------------------

City: exit
Goodbye!
```

## Roadmap

- [x] Build an interactive terminal prompt that accepts city names and supports exiting cleanly.
- [x] Look up city coordinates with Open-Meteo Geocoding.
- [x] Fetch and parse current temperature, apparent temperature, weather conditions, wind, and precipitation.
- [x] Recommend clothing based on how the weather feels, with rain, snow, thunderstorm, and wind advice.
- [x] Handle unknown cities and report weather lookup errors.
- [ ] Save user location preferences to a local configuration file.
- [x] Show a seven-day forecast with daily high and low temperatures and conditions.
- [ ] Add desktop alerts for severe weather warnings.

## Demo

Video walkthrough: (https://youtu.be/9yv5m-2_1-0)

## Author

Deeksha Dachepalli · [@deekshad15](https://github.com/deekshad15)
