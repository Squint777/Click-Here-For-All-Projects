grocery = {}

try:
    while True:
        i = input()
        i = i.upper()
        if i in grocery:
            grocery[i] += 1
        else:
            grocery.update({i: 1})
except EOFError:
    pass

grocery = dict(sorted(grocery.items()))
for item in grocery:
    print(grocery[item], item)
