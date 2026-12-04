def main():
    ...
    n = input("what time is it? ")
    n = convert(n)
    if n >= 7 and n <= 8:
        print("breakfast time")
    elif n >= 12 and n <= 13:
        print("lunch time")
    elif n >= 18 and n <= 19:
        print("dinner time")

def convert(time):
    ...
    time = time.replace(':', ' ')
    h, m = time.split()
    h = int(h)
    m = int(m)
    m = m*10/60
    m = m/10
    t = h + m
    t = float(t)
    return t


if __name__ == "__main__":
    main()

