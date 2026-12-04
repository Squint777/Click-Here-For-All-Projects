import re
import sys



def main():
    print(parse(input("HTML: ")))


def parse(s):
    extract = re.search(r"src=\"https?://(?:www\.)?youtube\.com/embed/([0-9a-zA-Z]+)\"", s)
    if extract:
        vid = extract.group(1)
        text = "https://youtu.be/" + vid
        return text
    else:
        return None


...


if __name__ == "__main__":
    main()
