let row = 7;
let col = 5;

for(let i = 0; i < row; i++)
{
    let pattern = "";

    for(let j = 0; j < col; j++)
    {
        if(
            (i == 0 && j == 2) ||
            (i == 1 && (j == 1 || j == 3)) ||
            (i >= 2 && j == 0) ||
            (i >= 2 && j == 4) ||
            (i == 3 && j >= 1 && j <= 3)
        )
        {
            pattern += "*";
        }
        else
        {
            pattern += " ";
        }
    }

    console.log(pattern);
}