# Tic-Tac-Toe Web Service

## Overview
A web service that lets the Tic-Tac-Toe web application save game information, including each player move, to flat files, and retrieve it to show a player's game history.

## Installation Guide
1. Clone the Repository
```git clone https://github.com/sherynac/tic-tac-toe-ws```
2. Run Maven command using Maven wrapper to get .war file
```./mvnw clean package```
3. Navigate to /bin of Payara folder using `cd` command
4. In /bin of Payara folder, start the server
```asadmin start-domain```
5. Deploy .war file to domain1 of Payara
```asadmin deploy <war-file-path>```
6. Use Postman collection to check endpoints

## Data Model
All records are stored as plain text files in the `/records` folder.

| File | Content | Format |
|------|---------|--------|
| `<gameid>.txt` | Moves of one game | One move per line: `gameid,playerid,symbol,location,datesave` |
| `<playerid>.txt` | Games of one player | One game ID per line |

| Field | Type | Description |
|-------|------|-------------|
| `gameid` | text (UUID) | ID of the game |
| `playerid` | text (UUID) | ID of the player who made the move |
| `symbol` | text | `X` or `O` |
| `location` | number | Cell number of the move on the grid, e.g. `4` |
| `datesave` | text | Time the move was saved, `yyyy-MM-dd HH:mm:ss` |

Example `records/<gameid>.txt`:

```
e35f5f93-51f7-4854-af72-fccc6f13bb55,5a1c2f0e-8b7d-4c3a-9e6f-2d4b8a7c1e90,X,4,2021-11-11 01:00:00
e35f5f93-51f7-4854-af72-fccc6f13bb55,b7e2d9c4-3f1a-4e8b-a6d5-90c3f2e1a4b7,O,0,2021-11-11 01:00:05
```

## API

Base URL: `https://{host}:{port}/{context-root}/rest`

Request and response bodies are JSON. No authorization is required. Every response includes a `msg` field.

| Method | Path | Purpose |
|--------|------|---------|
| POST | `/game/save` | Save one move |
| GET | `/player/{playerid}/games` | List a player's games |
| GET | `/game/{gameid}` | Get the moves of a game |

### POST `/game/save`

Headers: `Content-Type: application/json`, `Accept: application/json`

```json
{
  "gameid": "e35f5f93-51f7-4854-af72-fccc6f13bb55",
  "playerid": "5a1c2f0e-8b7d-4c3a-9e6f-2d4b8a7c1e90",
  "symbol": "X",
  "location": 4,
  "datesave": "2021-11-11 01:00:00"
}
```

| Code | `msg` |
|------|-------|
| 200 | `Record saved.` |
| 400 (missing body or invalid field) | `Record could not be saved.` |
| 500 | `The server ran into an unexpected exception.` |

The service creates `<playerid>.txt` and `<gameid>.txt` if they don't exist, records the game ID in the player file, and writes the move to the game file.

### GET `/player/{playerid}/games`

```json
{
  "list": [
    { "gameid": "e35f5f93-51f7-4854-af72-fccc6f13bb55" },
    { "gameid": "0c6a4e2b-7d9f-4b1e-8a3c-5f2e9d7b6a14" }
  ],
  "msg": "Records found."
}
```

### GET `/game/{gameid}`

```json
{
  "list": [
    {
      "gameid": "e35f5f93-51f7-4854-af72-fccc6f13bb55",
      "playerid": "5a1c2f0e-8b7d-4c3a-9e6f-2d4b8a7c1e90",
      "symbol": "X",
      "location": 4,
      "datesave": "2021-11-11 01:00:00"
    }
  ],
  "msg": "Records found."
}
```

Errors for both GET services:

| Code | `msg` |
|------|-------|
| 404 (file does not exist) | `Record not found.` |
| 500 | `The server ran into an unexpected exception.` |

## Web Application Requirements
- Call `POST /game/save` after every move.
- Provide a **History** link on at least one page that opens a screen listing the player's previous games in a table.
- When a game is selected, call `GET /game/{gameid}` and show its moves in ascending order of `datesave`.
- When a call fails, show the message for that status code (the `msg` values above).

### Optional: Replay
Recreate the game on the grid, showing the next move every 2 seconds until the game ends, with a button to replay the animation.

## Implementation Notes
- Add a game ID to `<playerid>.txt` only if it isn't already there. Otherwise every move adds a duplicate line and History lists the same game repeatedly.
- Check that `gameid` and `playerid` are valid UUIDs before using them in file names, to prevent access to files outside `/records`.