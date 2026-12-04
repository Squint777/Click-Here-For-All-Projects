words = str(input('camelCase: '))
letters = ['A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z']
snake = ''
for word in words:
    for letter in letters:
        if word == letter:
            snake += "_" + str(word)
        elif word == letter.lower():
            snake += word

print(snake.lower())
