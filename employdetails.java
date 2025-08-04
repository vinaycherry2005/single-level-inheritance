class teamleader {
    void id (){System.out.println("teamleader id");
    }
}
    class employ extends teamleader {
    void  details (){System.out.println("employdetails");

    }
    }
    public class employdetails{
        public static void main(String args[]){
            employ e =new employ();  
e.id();  
e.details();  
}
}