row = int(input("a:\n"))
col = int(input("b:\n"))
for i in range(row):
    for j in range(col):
        if i>=j or j == row-1:
            print("*",end=" ")
        else:
            print(" ",end=" ")
    print()