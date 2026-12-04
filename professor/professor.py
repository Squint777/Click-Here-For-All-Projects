import random


def main():
    score = 0
    level = get_level()
    for i in range (10):
        q = question(level)
        if q == True:
            score += 1
        else:
            continue
    print("Score: ", score)




def get_level():
    while True:
        level = input("Level: ")
        if level in ["1", "2", "3"]:
            return int(level)
        else:
            continue




def generate_integer(level):
    if level == 1:
        x = random.randint(0, 9)
        y = random.randint(0, 9)
    elif level == 2:
        x = random.randint(10, 99)
        y = random. randint(10, 99)
    else:
        x = random.randint(100, 999)
        y = random.randint(100, 999)
    return x, y




def question(level):
    x, y = generate_integer(level)
    ANS = x + y
    for i in range (3):
        ans = input(f"{x} + {y} = ")
        if ans == str(ANS):
            return True
        else:
            print("EEE")
    print(f"{x} + {y}= {ANS}")
    return False


if __name__ == "__main__":
    main()

