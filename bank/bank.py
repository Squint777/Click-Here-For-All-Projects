def main():
    i = str(input("Greeting: ")).lower().strip()

    if i[:5] == "hello":
        print("$0")
    elif i[0] == "h" and i[:5] != "hello":
        print("$20")
    else:
        print("$100")

main()
