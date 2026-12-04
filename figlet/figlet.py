import sys
import pyfiglet
import random



fnt = pyfiglet.Figlet()
fnt_ls = fnt.getFonts()

if len(sys.argv) == 3:
    if sys.argv[1] in ["-f", "--font"] and sys.argv[-1] in fnt_ls:
        txt = input("Input: ")
        print(pyfiglet.figlet_format(txt, sys.argv[-1]))
    else:
        sys.exit("incorrect format")
elif len(sys.argv) == 1:
    txt = input("Input: ")
    ran_fnt = random.choice(fnt_ls)
    print(pyfiglet.figlet_format(txt, ran_fnt))
else:
    sys.exit("incorrect format")




