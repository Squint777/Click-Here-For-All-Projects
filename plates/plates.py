
numbers = [ "1", "2", "3", "4", "5", "6", "7", "8", "9", "0"]
crap = [" ", "\'", ".", ","]
alpha = []
def main():
    plate = input("Plate: ")
    plate = plate.lower()
    if is_valid(plate):
        print("Valid")
    else:
        print("Invalid")

def is_valid(s):
    z = 0
    if len(s) < 2 or len(s) > 6:
        return False
    for char in s:
        if char.isdigit() == True and z == 0:
            z += 1
            if char == "0":
                return False
    if s[0: 2].isalpha() == False:
        return False
    if s[-1].isdigit():
        if s[-2].isdigit() == False:
            return False
    for char in s:
        if char in crap:
            return False
    return True



main()

