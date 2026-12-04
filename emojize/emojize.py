emojize = {
    ":1st_place_medal:": "🥇",
    ":thumbsup:": "👍",
    ":earth_asia:": "🌏",
    ":candy:": "🍬",
    ":ice_cream:": "🍨"
}


z = ""
str_emoji = input("Input: ")
str_emoji = str_emoji.replace("?", " ?")
splt_emoji = str_emoji.split()
for i in splt_emoji:
    if i == splt_emoji[-1]:
        if i in emojize:
            z += emojize[i]
        else:
            z += i
    elif i == splt_emoji[-2]:
        if splt_emoji[-1] == "?":
            if i in emojize:
                z += emojize[i]
            else:
                z += i
        else:
            z += i
            z += " "
    else:
        if i in emojize:
            z += emojize[i]
            z += " "
        else:
            z += i
            z += " "
print(f"Output: {z}")
