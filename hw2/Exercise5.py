def test_evaluation(a, b):
    return a

if __name__ == "__main__":
    # Passing a division by zero to test if Python evaluates it immediately
    print("Testing Python evaluation mode...")
    test_evaluation(1, 1 / 0)