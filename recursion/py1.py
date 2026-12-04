def sum(n):
    if n < 1:
        return 0
    total = n + sum(n - 1)
    return total
number = int(input("Number: "))
print(sum(number))
