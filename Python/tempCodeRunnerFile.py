num = int(input("Enter the number :\n"))
sum_1 = 0
for num in range(1, num):
    if num % 2 == 0:
        sum_1+=num
    print(sum_1)
