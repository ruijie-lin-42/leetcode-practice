public class AddBinary {

    static void main() {
        System.out.println(addBinary("11", "1"));
    }

    public static String addBinary(String a, String b) {
        boolean addOne = false;
        StringBuilder stringBuilder = new StringBuilder();
        char ac, bc;
        for (int i = 0; i < Math.max(a.length(), b.length()); i++) {
            ac = i >= a.length() ? '0' : a.charAt(a.length() - i - 1);
            bc = i >= b.length() ? '0' : b.charAt(b.length() - i - 1);
            if(ac == bc){
                if((ac & 3) == 1){
                    stringBuilder.append(addOne ? '1' : '0');
                    addOne = true;
                }else{
                    stringBuilder.append(addOne ? '1' : '0');
                    addOne = false;
                }
            }else{
                stringBuilder.append(addOne ? '0' : '1');
            }
        }
        if(addOne){
            stringBuilder.append('1');
        }
        return stringBuilder.reverse().toString();
    }


}


