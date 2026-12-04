import re
import sys


def main():
    print(count(input("Text: ")))


def count(s):
    repeat_ls = re.findall(r"\b\ *um[^a-zA-Z0-9]*\b", s, re.IGNORECASE)
    count = len(repeat_ls)
    return count


...


if __name__ == "__main__":
    main()
