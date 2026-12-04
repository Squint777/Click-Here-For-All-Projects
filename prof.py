import random
import sys

def main():
    try:
        Level = get_level()
        q = 0
        score = 0
        while True:
            q += 1
            tries = 0
            x, y = generate_integer(Level)
            while True:
                tries += 1
                ans = input(f"{x} + {y} = ")
                Ans = x + y
                if ans == str(Ans):
                    score += 1
                    break
                else:
                    if tries == 3:
                        print("EEE")
                        print(str(x) + " + " + str(y) + " = " + " " + str(Ans))
                        break
                    else:
                        print("EEE")
                        continue
            if q == 10:
                print(score)
                sys.exit()
            else:
                continue
    except EOFError:
        sys.exit()

def get_level():
    while True:
        level = input("Level: ")
        if level.isdigit() and int(level) in [1, 2, 3]:
            return int(level)
        else:
            continue

def generate_integer(level):
    if level == 1:
        x = random.randint(1, 9)
        y = random.randint(1, 9)
    elif level == 2:
        x = random.randint(10, 99)
        y = random.randint(10, 99)
    elif level == 3:
        x = random.randint(100, 999)
        y = random.randint(100, 999)
    else:
        sys.exit("ValueError")
    return x, y

if __name__ == "__main__":
    main()

main()
