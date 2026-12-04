import re
import sys


def main():
    print(validate(input("IPv4 Address: ")))


def validate(ip):
    if re.search(r"^(?:\d{1,3}\.){3}\d{1,3}$", ip):
        ad_num = ip.split(".")
        if len(ad_num) == 4:
            for i in ad_num:
                if int(i) > 255:
                    return False
            return True
        else:
            return False

    else:
        return False


...


if __name__ == "__main__":
    main()
