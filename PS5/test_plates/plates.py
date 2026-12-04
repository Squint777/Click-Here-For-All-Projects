def main():
    plate = input("Plate: ")
    if is_valid(plate):
        print("Valid")
    else:
        print("Invalid")


def is_valid(vanity):
    z = 0

    if 2 <= len(vanity) <= 6 and vanity[0].isalpha():

        for i in vanity:

            if not i.isdigit() and not i.isalpha():
                return False

            if i.isdigit() and z == 0:
                z += 1
                if i == "0":
                    return False
                elif vanity[vanity.index(i):].isdigit() == False:
                    return False
                else:
                    return True
            elif vanity.isalpha():
                return True

    else:
        return False

if __name__ == "__main__":
    main()
