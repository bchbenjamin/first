
import java . util . * ;
public class Dinosaur
{
    public static void main ( String args [] )
    {
        Scanner sc = new Scanner (System . in );
        System.out.println ("THINK OF A DINOSAUR");
        System.out.println ("ANSWER IN true OR FALSE");
        System.out.println ("DOES YOUR DINOSAUR HAVE GRABBING HANDS & BIRD-LIKE FEET");
        String a = sc.nextLine();
        if(a=="true")
           System.out.println ("YOU ARE THINKING OF A DINOSAUR WHICH BELONG TO THEROPODS");
        else
        { 
            System.out.println ("DOES YOUR DINOSAUR HAVE A LONG NECK");
            String b = sc.nextLine();
            if(b=="true")
                System.out.println ("YOU ARE THINKING OF A DINOSAUR WHICH BELONG TO SAUROPODS");
            else
            { 
                System.out.println ("DOES YOUR DINOSAUR HAVE AN ARMOUR , PLATES OR SPIKES ");
                String c = sc.nextLine();
                if(c=="true")
                {
                    System.out.println ("DOES YOUR DINOSAUR HAVE PLATES OR SPIKES running along its SPINE ");
                    String c1 = sc.nextLine();
                    if(c1=="true")
                        System.out.println ("YOU ARE THINKING OF A DINOSAUR WHICH BELONG TO STEGOSAUR");
                    else
                        System.out.println ("YOU ARE THINKING OF A DINOSAUR WHICH BELONG TO ANKYLOSAUR");
                    }              
                else
                {
                    System.out.println ("DOES YOUR DINOSAUR HAVE AN UNUSUAL HEAD WITH A THICK SKULL,A FRILL AND A HORN ");
                    String d = sc.nextLine();
                    if(d=="true")
                    {
                        System.out.println ("DOES YOUR DINOSAUR HAVE AN AMAZINGLY THICK SKULL WHICH IS EITHER FLAT OR DOOMED");
                        String d1 = sc.nextLine();
                        if(d1=="true")
                            System.out.println ("YOU ARE THINKING OF A DINOSAUR WHICH BELONG TO PACHYCEPHALOSAUR");
                        else
                            System.out.println ("YOU ARE THINKING OF A DINOSAUR WHICH BELONG TO CERATOPSIAN");
                    }         
                    else
                        System.out.println ("YOU ARE THINKING OF A DINOSAUR WHICH BELONG TO ORNITHOPOD");
                    }
                }
            }
        }
    }     