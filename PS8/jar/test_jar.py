import pytest
from jar import Jar


def test_capacity():
    j1 = Jar(13)
    assert j1._capacity == 13
    with pytest.raises(ValueError):
        Jar(-1)
    j2 = Jar()
    assert j2._capacity == 12

def test_size():
    j1 = Jar()
    j1.deposit(3)
    assert j1._size == 3


def test_deposit():
    j1 = Jar()
    with pytest.raises(ValueError):
        j1.deposit(13)

def test_withdraw():
    j2 = Jar()
    j2.deposit(3)
    assert str(j2) == "🍪🍪🍪"
    with pytest.raises(ValueError):
        assert j2.withdraw(4)
    j2.withdraw(2)
    assert str(j2) == "🍪"
