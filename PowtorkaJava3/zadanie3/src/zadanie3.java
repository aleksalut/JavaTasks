public class zadanie3 {
    private int age;
    public zadanie3(int age){
        this.age = age;
    }
    public int getAge(){
        return age;
    }
    public void yearPasses() {
        age++;
    }


        public String amIOld(){
            if(age <= 19){
                return "Teenager";
            }else{
                return "Adult";
            }

        }
    }

