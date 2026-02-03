# my_mastermind

## Description
Mastermind is a game composed of 9 pieces of different colors. A secret code is then composed of 4 distinct pieces.
The player has 10 attempts to find the secret code. After each input, the game indicates to the player the number of well placed pieces and the number of misplaced pieces.

Pieces are represented by numbers: '0' '1' '2' '3' '4' '5' '6' '7' '8'.

## Usage
Compile the game using:
```bash
javac my_mastermind.java
```

Run the game using:
```bash
java my_mastermind [options]
```

### Options
- `-c [CODE]`: specifies the secret code. If no code is specified, a random code will be generated.
- `-t [ATTEMPTS]`: specifies the number of attempts; by default, the player has 10 attempts.

### Example
```bash
java my_mastermind -c "0123"
```
