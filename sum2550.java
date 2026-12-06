class Main{
    public static void main(String[]args)
    {
        int sum = 0;
        for(int i=1;i<=100;i=i+1)
        {
            if(i %2 ==0){
            sum = sum + i;
            }
        } 
        System.out.print("Sum of all even from 1 to 100 is:" + sum);
    }
}