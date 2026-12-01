public class demoClass{
    public static void main(String[] args){
        Animal daniel = new Animal("orange", "tiger", 4, "Roar", true);
        Animal simon = new Animal("green", "snake", 0, "hisssss", true);

        daniel.print();
        System.out.println();
        simon.print();

                System.out.println();

    //    Animal anna = new Animal();
    //    anna.print();
        
   //     System.out.println(anna.getName());
   //     System.out.println(simon.getLegs());

        daniel.setColor("red");
        daniel.print();

        System.out.println(daniel);
    }//main
}//class