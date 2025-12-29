class practice {
    public static void main(String[] args) {
        int a=1;
        int b=2;
        int c=3;
        a=a+b+c;
        b=a-(b+c);
        c=a-(b+c);
        a=a-(b+c);
        // a=a+b;
        // b=a-b;
        // a=a-b;
        // b=b+c;
        // c=b-c;
        // b=b-c;
        System.out.println("a:"+a);
                System.out.println("b:"+b);
        System.out.println("c:"+c);

    }
}
