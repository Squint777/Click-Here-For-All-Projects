import sys
from tabulate import tabulate
import csv

def format_menu(menucsv):
    try:
        menu = []
        with open(menucsv) as file:
            reader = csv.reader(file)
            for line in reader:
                menu.append(line)
        return menu
    except FileNotFoundError:
        sys.exit("File does not exist")



if len(sys.argv) == 2 and sys.argv[1][-4:] == ".csv":
    menu = format_menu(sys.argv[1])
    print(tabulate(menu[1:], headers = menu[0], tablefmt="grid"))







elif len(sys.argv) == 1:
    sys.exit("Too few command-line arguments")
elif sys.argv[1][-4:] != ".csv":
    sys.exit("Not a CSV file")
else:
    sys.exit("Too many command-line arguments")





