import sys
import csv

if len(sys.argv) < 3:
    sys.exit("Too few command-line arguments")

elif len(sys.argv) > 3:
    sys.exit("Too many command-line arguments")

else:
    try:
        before = sys.argv[1]
        after = sys.argv[2]
        blist = []

        with open(before) as bfile:
            reader = csv.DictReader(bfile)
            for line in reader:
                house = line["house"]
                name = line["name"]
                last, first = name.split(", ")
                blist.append({"first": first, "last": last, "house": house})

        with open(after, "w") as ffile:
            writer = csv.DictWriter(ffile, fieldnames = ["first", "last", "house"])
            writer.writeheader()
            for row in blist:
                writer.writerow(row)

    except FileNotFoundError:
        sys.exit(f"Could not read {sys.argv[1]}")




