menu = {
    "Baja Taco": 4.25,
    "Burrito": 7.50,
    "Bowl": 8.50,
    "Nachos": 11.00,
    "Quesadilla": 8.50,
    "Super Burrito": 8.50,
    "Super Quesadilla": 9.50,
    "Taco": 3.00,
    "Tortilla Salad": 8.00
}
try:
    z = 0
    while True:
        i = input("Item: ")
        i = i.title()
        if i in menu:
            z += (menu[i])
            q = str(z)
            if q[-2] == ".":
                print("Total: $" + q + "0")
            else:
                print("Total: $" + q)
        else:
            continue
except EOFError:
    print("")
