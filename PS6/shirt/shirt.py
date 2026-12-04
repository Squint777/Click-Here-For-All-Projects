import sys
from PIL import Image, ImageOps
import os

if len(sys.argv) == 3:
    before = sys.argv[1]
    after = sys.argv[2]
    extension = [".jpg", ".jpeg", ".png"]
    extension1 = os.path.splitext(before)
    extension2 = os.path.splitext(after)

    if extension1[1] == extension2[1] and extension1[1] in extension and extension2[1] in extension:
        try:
            imageInput = Image.open(before)
        except FileNotFoundError:
            sys.exit("Input does not exist")
        shirt = Image.open("shirt.png")
        size = shirt.size
        imageInput = ImageOps.fit(imageInput, size)
        imageInput.paste(shirt, shirt)
        imageInput.save(after)

    else:
        sys.exit("Input and output have different extensions")



elif len(sys.argv) < 3:
    sys.exit("Too few command-line arguments")

else:
    sys.exit("Too many command-line arguments")


