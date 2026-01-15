# Loteria API SDK for Java

Official Java SDK for [Loteria API](https://loteria-api.com).

## Requirements

- Java 17 or higher
- Maven or Gradle

## Installation

### Maven

```xml
<dependency>
    <groupId>com.loteria-api</groupId>
    <artifactId>sdk</artifactId>
    <version>1.0.0</version>
</dependency>
```

### Gradle

```groovy
implementation 'com.loteria-api:sdk:1.0.0'
```

## Quick Start

```java
import com.loteriaapi.sdk.LoteriaApi;
import java.util.Map;

LoteriaApi api = new LoteriaApi("lat_xxx..."); // Get your API key at https://loteria-api.com

// Get latest Euromillones result
Map<String, Object> result = api.results.getLatest("euromillones");
Map<String, Object> data = (Map<String, Object>) result.get("data");
System.out.println(data.get("combination")); // [4, 15, 23, 38, 42]
```

## Usage Examples

### Get Latest Results

```java
import com.loteriaapi.sdk.LoteriaApi;
import java.util.Map;

LoteriaApi api = new LoteriaApi("lat_xxx...");

// Latest result for a specific game
Map<String, Object> euromillones = api.results.getLatest("euromillones");
Map<String, Object> primitiva = api.results.getLatest("primitiva");
Map<String, Object> bonoloto = api.results.getLatest("bonoloto");

// Latest results for ALL games
Map<String, Object> all = api.results.getLatestAll();
Map<String, Object> allData = (Map<String, Object>) all.get("data");
System.out.println(((Map<String, Object>) allData.get("euromillones")).get("combination"));
```

### Check Your Numbers

```java
import java.util.List;
import java.util.Map;

Map<String, Object> result = api.results.checkNumbers(
    "euromillones",
    List.of(4, 15, 23, 38, 42),
    List.of(3, 11) // Stars for Euromillones
);

Map<String, Object> data = (Map<String, Object>) result.get("data");
boolean isWinner = (Boolean) data.get("isWinner");

if (isWinner) {
    Map<String, Object> prize = (Map<String, Object>) data.get("prize");
    System.out.println("You won! Prize: " + prize.get("formattedPrize"));
    System.out.println("Category: " + prize.get("categoryName"));
} else {
    System.out.println("No luck. You matched " + data.get("mainNumbersMatched") + " numbers.");
}
```

### Query Historical Results

```java
// Results from a date range
Map<String, Object> results = api.results.getByDateRange(
    "euromillones",
    "2024-01-01",
    "2024-12-31",
    1,  // page
    10  // limit
);

// Results from a specific date
Map<String, Object> dateResults = api.results.getByDate("primitiva", "2024-06-15");

// Filter by minimum jackpot
Map<String, Object> params = Map.of(
    "minJackpot", 100000000,  // 100 million
    "year", 2024
);
Map<String, Object> bigJackpots = api.results.listByGame("euromillones", params);
```

### Get Upcoming Draws

```java
// All upcoming draws
Map<String, Object> upcoming = api.draws.listUpcoming();

// Next draw for each game
Map<String, Object> next = api.draws.getNextAll();
Map<String, Object> nextData = (Map<String, Object>) next.get("data");
Map<String, Object> euromillonesNext = (Map<String, Object>) nextData.get("euromillones");
System.out.println("Next Euromillones: " + euromillonesNext.get("drawDate"));
System.out.println("Jackpot: " + euromillonesNext.get("jackpotFormatted"));

// Upcoming draws for a specific game
Map<String, Object> euromillonesDraws = api.draws.listUpcomingByGame("euromillones");
```

## Available Game Types

| Slug | Name |
|------|------|
| `bonoloto` | Bonoloto |
| `euromillones` | Euromillones |
| `primitiva` | La Primitiva |
| `gordo` | El Gordo |
| `nacional` | Loteria Nacional |
| `eurodreams` | EuroDreams |
| `quiniela` | La Quiniela |
| `quinigol` | Quinigol |
| `lototurf` | Lototurf |
| `quintuple` | Quintuple Plus |

You can use string literals or the `GameType` enum:

```java
import com.loteriaapi.sdk.enums.GameType;

Map<String, Object> result = api.results.getLatest(GameType.EUROMILLONES.getValue());
// or
Map<String, Object> result = api.results.getLatest("euromillones");
```

## Error Handling

```java
import com.loteriaapi.sdk.LoteriaApi;
import com.loteriaapi.sdk.LoteriaApiException;

try {
    Map<String, Object> result = api.results.getLatest("euromillones");
} catch (LoteriaApiException e) {
    System.out.println("API Error: " + e.getErrorCode());
    System.out.println("Message: " + e.getMessage());
    System.out.println("Status: " + e.getStatusCode());

    if ("RATE_LIMIT_EXCEEDED".equals(e.getErrorCode())) {
        // Wait and retry
    }
    if ("TOKEN_LIMIT_EXCEEDED".equals(e.getErrorCode())) {
        // Upgrade plan or wait for reset
    }
}
```

## Configuration

```java
// Default configuration
LoteriaApi api = new LoteriaApi("lat_xxx...");

// Custom base URL
LoteriaApi api = new LoteriaApi("lat_xxx...", "https://custom.url");

// Full configuration
LoteriaApi api = new LoteriaApi(
    "lat_xxx...",                              // API key (required)
    "https://api.loteria-api.com/api/v1",      // Base URL
    60                                          // Timeout in seconds
);
```

## License

MIT
