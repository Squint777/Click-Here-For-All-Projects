#assign an empty list for storing the names
names = []
#make a string that we can add on and print
final_line = "Adieu, adieu, to"
#take name input until ctrl d
try:
    while True:
        name = input()
        names.append(name)

except EOFError:
#if there is one name just add the name with a space
    if len(names) == 1:
        final_line += " " + names[0]
#if there is more than one name, take each one at a time
    elif len(names) > 1:
        for n in names:
#add the "and" before the last name
            if n == names[-1]:
                final_line += " and " + n
            else:
#if there are only two names dont add a comma
                if n == names[-2] and len(names) == 2:
                    final_line += " " + n
                else:
                    final_line += " " + n + ","
    print(final_line)
