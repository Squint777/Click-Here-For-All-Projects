import re
import sys


def main():
    print(convert(input("Hours: ")))


def convert(s):
    time = re.search(r"^(\d{1,2}):?(\d{2})?\ (AM|PM)\ to\ (\d{1,2}):?(\d{2})?\ (AM|PM)$", s)
    if time:
        hour1 = ""
        hour2 = ""
        minute1 = ":00"
        minute2 = ":00"
        if time.group(2):
            if int(time.group(2)) < 60:
                minute1 = ":" + time.group(2)
            else:
                raise ValueError
#################################################
        if time.group(5):
            if int(time.group(5)) < 60:
                minute2 = ":" + time.group(5)
            else:
                raise ValueError
#################################################
        if int(time.group(1)) < 13:
            hour1 += time.group(1)
            hour1 = int(hour1)
            if time.group(3) == "PM":
                if hour1 != 12:
                    hour1 += 12
            else:
                if hour1 == 12:
                    hour1 -= 12
            hour1 = f"{hour1:02d}"
        else:
            raise ValueError
################################################
        if int(time.group(4)) < 13:
            hour2 += time.group(4)
            hour2 = int(hour2)
            if time.group(6) == "PM":
                if hour2 != 12:
                    hour2 += 12
            else:
                if hour2 == 12:
                    hour2 -= 12
            hour2 = f"{hour2:02d}"
        else:
            raise ValueError
        result = hour1 + minute1 + " to " + hour2 + minute2
        return result
    else:
        raise ValueError
if __name__ == "__main__":
    main()
