public class Animal{

    private String color;
    private String name;
    private int numOfLegs;
    private String sound;
    private boolean landAnimal;

   //default constructor
       public Animal(){
        color = "brown";
        name = "cat";
        numOfLegs = 4;
        sound = "Meow";
        landAnimal = true;
    }

    //standard constructor
        public Animal(String c, String n, int l, String s, boolean land){
               color = c;
               name = n;
               numOfLegs=l;
               sound = s;
               landAnimal= land; 
        }

    //getters
/* getColor returns the color of the Animal
    Postconidition:  returns color (String) */

        public String getColor(){
            return color;
        }

/* getName returns the name of the Animal
    Postconidition:  returns name (String) */

        public String getName(){
         return name;
       }

/* getLegs returns the number of legs of the Animal
    Postconidition:  returns numOfLegs (int)  */

        public int getLegs(){
            return numOfLegs;
        }
/* getSound returns the sound of the Animal
    Postconidition:  returns sound (String) */

        public String getSound(){
            return sound;
        }

 /* getLandAnimla returns true if the Animal is a land animal, false otherwise
    Postconidition:  returns landAnimal (boolean) */

        public boolean getLandAnimal(){
            return landAnimal;
        }

    //setters


/* setColor changes the color of the instance to newColor(String) 
    Precondition:  newColor(String)
*/
    public void setColor(String newColor){
        color = newColor;   
    }

/* setLegs changes the number of legs of the instance to newLegs(int) 
    Precondition:  newLegs(int)
*/
    public void setLegs(int newLegs){
        numOfLegs = newLegs;   
    }

    public void print(){
        System.out.println("The animal we are researching is called a " + name);
        System.out.println("This animal has " + numOfLegs + " and is colored " + color);
        System.out.println("Beware of its loud " + sound);
   }


    public String toString(){
        return "The most amazing animal is " + name + " which has " + numOfLegs + " legs";

    }
}