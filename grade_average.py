#set total to zero
#set grade counter to zero
#set grades to a list of ten grades

#for each grade in the grades list
##add the grade to the total
#add to the grade counter

#set the average to the total divided by the number of grades
#display the class average.

total = 0
grade_counter = 0
grades = [78, 76, 71, 87, 83, 90, 57, 79, 82, 94]

for grade in grades:
    total += grade
    grade_counter += 1

    average = total / grade_counter
       average = total / 10
print(f'the class average is, {average}')








sum = 0
counter = 0

grade_number = int(input("enter grade from 0: "))


while grade_number != -1:

    sum += grade_number
    counter += 1
    grade_number = int(input("enter grade from 0: "))

    

if counter != 0:
    average = sum/ counter
    print (f'the class average is  {average:.2f}')
else:
    print("no grades entered: ")

