def fact(n):
    if n < 0:
        raise ValueError("Factorial does not accept negative numbers.")
    if n == 0:
        return 1
    return n * fact(n - 1)

def fib(n):
    if n < 0:
        raise ValueError("Fibonacci does not accept negative numbers.")
    if n <= 1:
        return n
    return fib(n - 1) + fib(n - 2)

if __name__ == "__main__":
    # Testing negative numbers to trigger the exception
    try:
        print("Testing fact(-5)...")
        fact(-5)
    except ValueError as e:
        print(f"Exception caught successfully: {e}")

    # Testing a large integer
    print("\nTesting fact(100)...")
    print(f"Result: {fact(100)}")
    
    # Note: Running fib(100) is omitted from this test block because the exponential time complexity will freeze terminal