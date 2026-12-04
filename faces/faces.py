def main():
    n = str(input())
    n = change(n)
    print(n)
def change(n):
    n1 = n.replace(":)", "🙂")
    n = n1.replace(":(", "🙁")
    return n

main()




