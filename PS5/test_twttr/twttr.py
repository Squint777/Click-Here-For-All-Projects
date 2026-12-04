vowels = ["a", "e", "i", "o", "u"]

def main():
    word = input("Input: ")
    print(shorten(word))



def shorten(word):
    z = ''
    if word == str(word):
        for letter in word:
            if letter.lower() in vowels:
                None
            else:
                z += letter
        return z



if __name__ == "__main__":
    main()
