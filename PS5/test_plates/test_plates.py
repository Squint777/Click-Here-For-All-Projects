from plates import is_valid

def main():
    test_allDigit()
    test_allAlpha()
    test_firstDigit()
    test_char()
    test_length()



def test_digit():
    assert is_valid("555") == False
    assert is_valid("cs50") == True
    assert is_valid("cs05") == False
    assert is_valid("cs50x") == False


def test_allAlpha():
    assert is_valid("hello") == True
    assert is_valid("HELLO") == True




def test_char():
    assert is_valid("hello_7") == False
    assert is_valid("cs 50") == False


def test_length():
    assert is_valid("h") == False
    assert is_valid("hellohello") == False



