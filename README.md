# Learn Python

My Python exercises from the Fundamentals of Computer Programming course at Akademia WSB. The final project is a console calculator.

## How to run

```
python3 06-final-project/main.py
```

## Features

- Shows a menu and repeats it after each operation
- Adds, subtracts, multiplies and divides two numbers
- Shows a message when you divide by zero
- Shows a message when you choose an unknown option
- Ends when you choose 0

## Limitations

- The program assumes the numbers are typed correctly. Text instead of a number stops it with an error.
- It works with only two numbers at a time.

## Test examples

| Test | Input | Expected result |
| --- | --- | --- |
| Addition | 1, 2, 3, 0 | 5.0 |
| Subtraction | 2, 2, 5, 0 | -3.0 |
| Multiplication | 3, 4, 2.5, 0 | 10.0 |
| Division | 4, 9, 2, 0 | 4.5 |
| Division by zero | 4, 1, 0, 0 | zero message, menu continues |
| Wrong option | 7, 0 | Unknown option, menu continues |
| Several operations | 1, 2, 3, 3, 4, 2.5, 0 | 5.0 and 10.0 |
| Exit | 0 | End of program |