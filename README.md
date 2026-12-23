# Assignment 2 - Playlist

## 1. About

This Java program lets you add, move and remove songs in a playlist. Each song has one artist and counts its plays and likes. Playlists can share the same song.

![Class diagram](docs/classes.png)

## 2. How to run

Use JDK 17 or newer. Run these commands in the project folder.

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main output

![Playlists and shared plays](docs/screenshots/main1.png)

![Song removal and array copy](docs/screenshots/main2.png)

### Test results

![All 11 tests passed](docs/screenshots/tests.png)

## 3. How it works

- **getArtist()** returns the same artist because its data cannot change.
- **getSongs()** copies the array so replacing a song in the copy leaves the playlist unchanged.
- **Aggregation** means a song can exist outside a playlist. Removing it from one playlist leaves it in the others.
- **Bug fix** — `get(0)` skipped the first song. I changed `index > 0` to `index >= 0`.

## 4. AI use

ChatGPT helped me with reviewing and testing code, using GIT and creating README.
