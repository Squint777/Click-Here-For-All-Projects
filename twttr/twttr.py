 V = ['A', 'E', 'I', 'O', 'U']
A = ['B', 'C', 'D', 'F', 'G', 'H', 'J', 'K', 'L', 'M', 'N', 'P', 'Q', 'R', 'S', 'T', 'V', 'W', 'X', 'Y', 'Z']
N = ['?','1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '\'']
Z = ''
I = input('Input: ')
for i in I:
    if i.lower() in V:
        None
    elif i.upper() in A or i in N or i == ' ':
        Z += i

print('Output: ', Z)
