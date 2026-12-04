import sys

def count(fileName):
    try:
        with open(fileName) as file:
            reader = file.readlines()
        valueCount = 0
        for line in reader:
            line = line.strip()
            if line != '' and line.startswith("#") == False:
                valueCount += 1
        return valueCount
    except FileNotFoundError:
        sys.exit("File does not exist")

if len(sys.argv) == 2:
    fileName = sys.argv[1]
    if fileName[-3:] == ".py":
        print(count(fileName))
    else:
        sys.exit("Not a python file")
elif len(sys.argv) == 1:
    sys.exit("Too few command-line arguments")
else:
    sys.exit("Too many command-line arguments")
