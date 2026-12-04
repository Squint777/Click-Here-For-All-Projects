import requests
import json
import sys

def bit_USD():
    bit_index = requests.get("https://api.coindesk.com/v1/bpi/currentprice.json").json()
    for currency, data in bit_index["bpi"].items():
        if currency == "USD":
            return data["rate_float"]

try:

    if len(sys.argv) == 2 and sys.argv[1].isalpha() == False:
        price = bit_USD()
        total = float(price) * float(sys.argv[1])
        print(f"${total:,.4f}")

    elif len(sys.argv) == 1:
        sys.exit("Missing command-line argument")

    else:
        sys.exit("Command-line argument is not a number")








except requests.RequestException:
    sys.exit("error")

