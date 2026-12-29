class AnonymousClasses {
    public static void main(String[] args){
        int a=10,b=20;
        Thread t1=new Thread(new Runnable() {
            public void run(){
                System.out.println("Addition: "+(a+b));
            }
        });
        Thread t2=new Thread(new Runnable() {
            public void run(){
                System.out.println("Subtraction:"+(a-b));
            }
        });
        Thread t3=new Thread(new Runnable() {
            public void run(){
                System.out.println("Multiplication:"+(a*b));
            }
        });
        t1.start();
        t2.start();
        t3.start();
    }
}