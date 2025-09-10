class Patt3{
    public static void main(String[] args){
        for(int i = 1; i <= 5; i++){
            int count = 1;
            for(int j = 1; j <= (i * 2) - 1; j++){
                if(j % 2 == 0){
                    System.out.print("*");
                } else {
                    System.out.print(count);
                    count+=2;
                }
            }
            System.out.println();
        }
    }
}