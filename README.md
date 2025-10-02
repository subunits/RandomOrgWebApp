# RandomOrgWebApp

A minimal **WebLogic-deployable WAR** that fetches true random numbers from **RANDOM.ORG** using the **free JSON-RPC API key**.

---

## Features

- Uses **Jakarta EE / Servlet 6.0**.  
- Calls **RANDOM.ORG JSON-RPC v4** API to generate random integers.  
- Free-tier API key supported.  
- Returns **JSON output** in the browser.  
- Minimal dependencies, ready for deployment in WebLogic.  

---

## Project Structure

```
RandomOrgWebApp/
│
├── RandomApiKeyServlet.java
├── index.jsp
├── web.xml
└── pom.xml
```

---

## Setup

1. **Get a free API key** from [https://api.random.org/api-keys](https://api.random.org/api-keys).  
2. Insert your API key into `RandomApiKeyServlet.java`:

```java
private static final String API_KEY = "YOUR_FREE_API_KEY";
```

3. Build the WAR using Maven:

```bash
mvn clean package
```

→ Produces `target/RandomOrgWebApp.war`

4. Deploy the WAR in **WebLogic Server** via Admin Console.

---

## Usage

- Landing page:  
```
http://localhost:7001/RandomOrgWebApp
```
- Fetch random numbers:  
```
http://localhost:7001/RandomOrgWebApp/random
```

Returns a JSON response like:

```json
{
  "jsonrpc": "2.0",
  "result": {
    "random": {
      "data": [42, 7, 88, 19, 56]
    },
    "bitsUsed": 16,
    "bitsLeft": 999984,
    "requestsLeft": 9999
  },
  "id": 1
}
```

---

## Dependencies

- Jakarta Servlet API (provided by WebLogic)  
- Jakarta JSON Processing (JSON-P)  

---

## Notes

- The **free API key** has a limited quota per month.  
- The servlet returns raw JSON; no HTML formatting is applied.  
- Suitable for quick demos or lightweight production use with low volume.
