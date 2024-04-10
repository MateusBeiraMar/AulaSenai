public class Main {
    public static void main(String[] args) {
        int[] VetorInt = new int[10];
        String[] VetorString = new String[10];

        for (int i=0;i<VetorInt.length;i++) {
            System.out.printf("Vetor num %d: %d\n",i, VetorInt[i]);
        }

        for (int i=0;i<VetorString.length;i++) {
            System.out.printf("Vetor num %d: %s\n",i, VetorString[i]);
        }

        for (String set: VetorString){
            System.out.println(set);
        }

        System.out.printf("Vetor num 14: %d\n", VetorInt[14]);

    }
}