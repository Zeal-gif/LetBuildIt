#py chapter 2

#2.1
x= 2
2 + 2 10
x=
5 = 5

#2.2




#2.3
#grade = int(input('enter grade: '))

if grade >= 90:
    print("congratulations! your grade of 91 earns you an A in this course"):
else:
    print("your grade is low so you failed this course"):
    
    
#2.4
27.5 + 2 = 29.5
27.5 - 2 = 25.5
27.5 * 2 = 55
27.5 / 2 = 13.75
27.5 // 2 = 13
27.5 ** 2 = 756.25


#2.5
radius = 2
pi = 3.14159

diameter = 2 * radius
circumfrence  = 2 * pi *radius
area = pi * radius ** 2

print("diameter", diameter)
print("circumfrence", circumfrence)
print("area", area)



#2.6
number = int(input('enter number: '))
#number = 0:
if number % 2 == 0:
    print(even number):
else:
    print(odd number):

#2.7

number = int(input('enter number:

if 1024 % 4 == 0:
    print("1024 is a multiple of 4"):
else:
    print("1024 is not a multiple of 4")
if 10 % 2 == 0:
    print("it is a multiple of 2"):
else:
    print("is is not a multiple of 2"):

#2.8
print("number\tsquare\tcube")
for number in ramge(0. 126)

square = number **2
cube = number **3
print(number, "\t", square, "\t", cube)


#2.9
print(ord('A'))
print(ord('B'))
print(ord('C'))
print(ord('D'))
print(ord('a'))
print(ord('b'))
print(ord('c'))
print(ord('d'))
print(ord('0'))
print(ord('1'))
print(ord('2'))
print(ord('$'))
print(ord('*'))
print(ord('+'))
print(ord(' '))


#2.10
number1 = int(input('enter number: '))
number2 = int(input('enter number: '))
number3 = int(input('enter number: '))

sum = number1 + number2 + umber3
average = sum/3
product = number1 * number2 * number3

smallest = number1:
largest = number1:

if  number2 < smallest:
    smallest = number2

if  number3 < smallest:
    smallest = number3
    
if  number2 > largest:
    largest = number2

if  number3 > largest:
    largest = number3


print("sum", sum)
print("average" average)
print("product" product)    
print("smallest number is" , smallest)
print("largest number is" , largest)

#2.11
number = int(input('enter ffive digit number: '))

number1 = num // 10000
number2 = (num // 1000) % 10
number3 = (num // 100) % 10
number4 = (num // 10) % 10
number5 = 10 % 10
print(number1, number2, number3, number4, number5)


#2.12

principal = 1000
rate = 0.07

amount10 = principal * (1 + rate) ** 10
amount20 = principal * (1 + rate) ** 20
amount30 = principal * (1 + rate) ** 30

print("in 10 years", amount10)
print("in 20 years", amount20)
print("in 30 years", amount30)

2.13
number = 2 ** 100
print(number)

number = 2 ** 400
print(number)

number = 2 ** 500
print(number)

number = 2 ** 1000
print(number)

#2.14

age = int(input("enter your age"))

maximum_heart_rate = 220 - age

minimum_target  = maximum_heart_rate * 0.05 
maximum_ target =  maximum_heart_rate * 0.85 

print("maximum heart rate", maximum_heart_rate)
print("minimum target heart rate", miminum_target)
print("maximum target heart rate", maximum_target)


#2.15

number1 = float(input("Enter first number"))
number2 = float(input("Enter second number"))
number3 = float(input("Enter third number"))

if number1 <= number2 and number2 <= number3:
    print(number1, number2, number3)
    
elif number1 <= number3 and number3 <= number2:
    print(number1, number3, number2)

elif number2 <= number3 and number3 <= number1:
    print(number2, number3, number1)
    
elif number2 <= number1 and number1 <= number3:
    print(number2, number1, number3)

elif number3 <= number2 and number2 <= number1:
    print(number3, number2, number1)

else:
    print(number3, number1, number2)










