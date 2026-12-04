from bank import value

def main():
    test_hello()
    test_h()
    test_none()


def test_hello():
    assert value("Hello, world") == 0


def test_h():
    assert value("Hey, how are you doing?") == 20


def test_none():
    assert value("Greetings") == 100

if __name__ == "__main__":
    main()
