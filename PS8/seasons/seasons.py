import datetime
import inflect
import sys

class Time:

    def __init__(self, callendar):
        try:
            year, month, day = callendar.split("-")
            self.year =int(year)
            self.month = int(month)
            self.day = int(day)
            self.check = datetime.date(self.year, self.month, self.day)
        except ValueError:
            sys.exit("Invalid date")



    def todays_date():
        return datetime.date.today()

    def __sub__(self, other):
        date1 = datetime.datetime(self.year, self.month, self.day)
        date2 = datetime.datetime(other.year, other.month, other.day)
        date3 = date1 - date2
        return date3.days

    def cal_min(days):
        return days * 1440

    def int_word(minutes):
        p = inflect.engine()
        convert = p.number_to_words(minutes, andword = "")
        convert = convert[0].upper() + convert[1:]
        return convert





def main():
    callendar = input("Date of Birth: ")
    birth = Time(callendar)
    today = Time.todays_date()
    today = Time(str(today))
    total = today - birth
    total = Time.cal_min(total)
    total = Time.int_word(total)
    print(total + " minutes")








if __name__ == "__main__":
    main()
