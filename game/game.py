from random import randint
import sys

def main():
    while True:
        level = input("Level: ")
        if level.isdigit() and int(level) > 0:
            break
        else:
            continue
    while True:
        guess =  input("Guess: ")
        if guess.isdigit() and int(guess) >= 0:
            if status(level, guess) == "Just right!":
                break
            else:
                print(status(level, guess))
                continue
        else:
            continue
    sys.exit(status(level, guess))

def status(n, g):
    n = int(n)
    g = int(g)
    r = randint(1, n)
    if g > r:
        return("Too large!")
    elif g < r:
        return("Too small!")
    else:
        return("Just right!")

main()
