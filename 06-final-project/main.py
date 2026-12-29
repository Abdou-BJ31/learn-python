choice = ""

while choice != "0":
    print("=== CALCULATOR ===")
    print("1. Add")
    print("2. Subtract")
    print("3. Multiply")
    print("4. Divide")
    print("0. Exit")

    choice = input("Choose an option: ")

    if choice in ["1", "2", "3", "4"]:
        a = float(input("First number: "))
        b = float(input("Second number: "))

        match choice:
            case "1":
                print("Result:", a + b)
            case "2":
                print("Result:", a - b)
            case "3":
                print("Result:", a * b)
            case "4":
                if b != 0:
                    print("Result:", a / b)
                else:
                    print("Error: cannot divide by zero")
    elif choice == "0":
        print("End of program")
    else:
        print("Unknown option")  