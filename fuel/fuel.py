while True:
    n = input("Fraction: ")
    n = n.replace("/", " / ")
    n = n.replace("-", " - ")
    x, r, y = n.split()
    if x.isdigit() == True and y.isdigit() == True and y != "0" and r == "/":
        x = int(x)
        y = int(y)
        if x == round(x) and y == round(y) and x <= y:
            break

i = x / y
i = i * 100
i = round(i)
if x == y or i >= 99:
    print("F")
elif i <= 1:
    print("E")
else:
    i = str(i)
    print(f"{i}%")

