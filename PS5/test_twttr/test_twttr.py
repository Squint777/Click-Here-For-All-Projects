from twttr import shorten

def test_int():
    assert shorten(1) == None

def test_upper():
    assert shorten("TWITTER") == "TWTTR"

def test_lower():
    assert shorten("twitter") == "twttr"

def test_digit():
    assert shorten("Tw1tt3r") == "Tw1tt3r"

def test_space():
    assert shorten("Twitter Twitter") == "Twttr Twttr"

