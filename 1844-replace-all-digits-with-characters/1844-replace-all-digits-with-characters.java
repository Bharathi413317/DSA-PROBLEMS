// class Solution {
//     public String replaceDigits(String s) {
//         StringBuilder sb=new StringBuilder();
//         sb.append(s.charAt(0));
//         for(int i=1;i<s.length();i++){
//               if(i%2==1){
//                 int a=s.charAt(i)-'0';
//                 char b=s.charAt(i-1)+a;
//                 sb.append(b);

//             }else{
//                 sb.append(s.charAt(i));
//             }


//         }return sb.toString();
//     }
// }
class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        sb.append(s.charAt(0));

        for(int i=1;i<s.length();i++){
            if(i%2==1){
                int a=s.charAt(i)-'0';
                char b=(char)(s.charAt(i-1)+a);
                sb.append(b);
            }else{
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}