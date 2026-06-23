package Java.app;

class CommandLine {
    public static void main(String[] args) {

        if(args.length > 0) {
            System.out.println("Name: " + args[0]);
        } else {
            System.out.println("Please provide a command line argument.");
        }
    }
}