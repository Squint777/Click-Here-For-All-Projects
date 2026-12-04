i = str(input('expression: '))
x, r, y = i.split()
x = float(x)
y = float(y)
if r == ('+'):
    print(round(x + y, 1))
elif r == ('-'):
    print(round(x - y, 1))
elif r == ('*'):
    print(round(x * y, 1))
else:
    print(round(x / y, 1))
