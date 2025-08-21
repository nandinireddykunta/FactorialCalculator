principal = float(input("Enter principal amount: "))
rate = float(input("Enter rate of interest: "))
time = float(input("Enter time in years: "))

# Formula: (P × R × T) / 100
si = (principal * rate * time) / 100
print("Simple Interest:", si)
