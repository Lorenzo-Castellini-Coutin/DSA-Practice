def shortcut(s):
    vowels ="aeiou"
    
    for letter in vowels:
        s = s.replace(letter, "")
    return s