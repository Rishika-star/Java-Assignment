public class SystemInfo{
    public static void main(String[] args){
        
        System.out.println("-----------SYSTEM INFORMATION------------");
        System.out.println("OS Name: "+System.getProperty("os.name"));
        System.out.println("OS Architecture: "+System.getProperty("os.arch"));
        System.out.println("Java Version: "+System.getProperty("java.version"));
        System.out.println("User Name: "+System.getProperty("user.name"));
        System.out.println("Current Directory: " + System.getProperty("user.dir"));
    }
}