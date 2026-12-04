from seasons import Time
import pytest

def test_minutes():
    assert Time.cal_min(1) == 1440

def test_int_to_word():
    assert Time.int_word(1440) == "One thousand, four hundred forty"

def test_sub():

    date1 = Time("2024-05-01")
    date2 = Time("2024-04-30")
    assert date1 - date2 == 1

def test_time():
    with pytest.raises(SystemExit):
        Time("2000-31-31")
