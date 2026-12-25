passed = 0
failed = 0

for student in range(10):

	result = int(input("enter result (1=pass,2=fail): "))

	if result == 1:
		passed = passed + 1
	else:
		failed = failed + 1
		
print("the students passed ", passed)
print("the student failed ", failed)

if passed > 8:
	print("bonus to the facilitator ")
	
