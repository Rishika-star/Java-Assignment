
public class SystemInfo {
    public static void main(String[] args) {

        String javaVersion = System.getProperty("java.version");
        String osName      = System.getProperty("os.name");
        String userName    = System.getProperty("user.name");
        String osArch      = System.getProperty("os.arch");
        String workingDir  = System.getProperty("user.dir");

        System.out.println("=== SYSTEM INFORMATION UTILITY ===");
        System.out.println("\nEXPECTED OUTPUT");
        System.out.println("SYSTEM INFORMATION");
        System.out.println("Java Version: " + javaVersion);
        System.out.println("Operating System: " + osName);
        System.out.println("User Name: " + userName);
        System.out.println("Architecture: " + osArch);
        System.out.println("Working Directory: " + workingDir);
        System.out.println("==================================");
    }
}
