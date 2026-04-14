package Spring;

public class rough
{
    public static void main(String[] args)
    {
        int[] arr= {102,102,23,34,45,11,22,33,44,10,20};
        int l = Integer.MIN_VALUE;
        int sl = Integer.MIN_VALUE;
        for (int num: arr){
            if (num > l)
            {
                sl = l;
                l = num;
            }
            else if(num > sl && num != l)
            {
                sl = num;
            }
        }

        System.out.println(sl);
    }
}
