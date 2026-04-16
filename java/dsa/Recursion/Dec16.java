package DSA.Recursion;

import java.util.ArrayList;

public class Dec16 {
    public static void main(String[] args) {
//        String str="Hello";
//       String ans = "";
//       ArrayList<String> du=subSet(str,ans);
//       System.out.println(du.size());
//       int[] arr= {1,2,3,2};
//       Arrays.sort(arr);
//       ArrayList<ArrayList<Integer>> tu=new ArrayList<>();
//        tu.add(new ArrayList<>());
//       subSetItterative(arr,tu);
//        System.out.println(tu);
//        String num="";
//        comb(num,"");
//        dice("",7);
    }
    private static void dice(String pro,int un) {
        if(un==0){
            System.out.println(pro);
            return;}
        for(int i=1;i<=un;i=i+2) {
            dice(pro+Integer.toString(i),un-i);
        }
    }

    static char helper(int i){
        String s=" adgjmpsvy";
        return s.charAt(i);
    }
    private static void comb(String unpro, String pro) {
        if(unpro.isEmpty()){
            System.out.println(pro);
            return;}

        int i=Integer.parseInt(unpro.substring(0,1));
        comb(unpro.substring(1),pro+helper(i));
        comb(unpro.substring(1),pro+(char)(1+helper(i)));
        if(i!=9)
            comb(unpro.substring(1),pro+(char)(2+helper(i)));
    }

    private static void subSetItterative(int[] arr,ArrayList<ArrayList<Integer>> tu) {
        for(int x:arr)
        {
            ArrayList<ArrayList<Integer>> t=new ArrayList<>();
            for(ArrayList<Integer> ar:tu)
            {
                ArrayList<Integer> two= new ArrayList<>(ar);
                two.add(x);
                t.add(two);
            }

            tu.addAll(t);
        }
    }


    private static ArrayList<String> subSet(String  s,String ans)
    {
        ArrayList<String> temp=new ArrayList<>();
        if(s.length()==0)
        {temp.add(ans);
            return temp;}
        ArrayList<String> noadd=subSet(s.substring(1),ans);
        ans+=s.charAt(0);
        ArrayList<String> add=subSet(s.substring(1),ans);
        add.addAll(noadd);
        return add;

    }
}
