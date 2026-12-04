from validator_collection import validators


def main():
    email_input = input("What's your email address? ")
    print(validate(email_input))

def validate(input):
    try:
        response = validators.email(input)
    except ValueError:
        return "Invalid"
    return "Valid"
main()
