# Largest Number Finder
## Description

This Java program finds the largest integer from a sequence of numbers entered by the user. The program reads integers until it encounters a zero (0), which serves as the termination signal.
Features

    Reads a sequence of integers from standard input

    Continuously tracks the largest number encountered

    Stops processing when a zero (0) is entered

    Handles input safely to prevent exceptions

    Efficiently processes numbers with O(n) time complexity

## How It Works

    The program initializes a scanner to read input from the console

    It enters a loop that continues until either:

        A zero (0) is entered, OR

        There is no more integer input available

    For each number entered, it compares against the current largest value

    Once the loop terminates, it prints the largest number found
