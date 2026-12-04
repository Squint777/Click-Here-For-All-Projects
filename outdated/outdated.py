
MM = {
    "January": 1,
    "jan" : 1,
    "February": 2,
    "March": 3,
    "April": 4,
    "May": 5,
    "June": 6,
    "July": 7,
    "August": 8,
    "September": 9,
    "October": 10,
    "November": 11,
    "December": 12
}



# if the week/day is less than 10, it will be follow a 0

def Y_M_D(year, month, day):
    if day  <10 and month < 10:
        return str(year) + "-" + "0" + str(month) + "-" + "0" + str(day)
    elif day < 10:
        return str(year) + "-" + str(month) + "-" + "0" + str(day)
    elif month < 10:
        return str(year) + "-" + "0" + str(month) + "-" + str(day)
    else:
        return str(year) + "-" + str(month) + "-" + str(day)


while True:
    date = input("Date: ")

    if "/" in date:
            date = date.replace("/", " ")
            month, day, year = date.split()
            if month.isdigit():
                month = int(month)
                day = int(day)
                if month <= 12 and day <= 31:
                    print(Y_M_D(year, month, day))
                    break

    elif "," in date:
        date = date.replace(",", "")
        month, day, year = date.split()
        if day.isdigit() and year.isdigit():
            day = int(day)
            year = int(year)
            if month in MM and day <= 31:
                month = MM[month]
                month = int(month)
                print(Y_M_D(year, month, day))
                break


