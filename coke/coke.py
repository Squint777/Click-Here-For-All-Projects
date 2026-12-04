
a = 50
print("Amount Due: " + str(a))
while True:
    i = int(input("Insert Coin: "))
    if i in [25, 10, 5]:
        a -= i
        if a > 0:
            print("Amount Due: " + str(a))
        elif a == 0:
            print("Change Owed: " + str(a))
            break
        elif a < 0:
            break
    else:
        print("Amount Due: " + str(a))
        
print("Change Owed: " + str(a * -1))
