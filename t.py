def main():
    plate = input("Enter a vanity plate: ")

    if is_valid(plate):
        print("Valid")
    else:
        print("Invalid")

def is_valid(plate):
    if has_min_length(plate) and has_max_length(plate) and starts_with_letters(plate) and has_valid_numbers(plate) and has_no_punctuation(plate):
        return True
    else:
        return False

def has_min_length(plate):
    return len(plate) >= 2

def has_max_length(plate):
    return 2 <= len(plate) <= 6

def starts_with_letters(plate):
    return plate[:2].isalpha()

def has_valid_numbers(plate):
    if plate[-1].isdigit() and plate[2].isdigit() and plate[2] != '0':
        return True
    else:
        return False

def has_no_punctuation(plate):
    return all(c.isalnum() for c in plate)

if __name__ == "__main__":
    main()
