public class Banner {
    private static final String RESET = "\u001B[0m";
    private static final String CYAN = "\u001B[36m";

    public static void print() {
        try (InputStream in = Banner.class.getResourceAsStream("/banner.txt")) {
            if (in == null) { System.out.println("Warden"); return; }
            String logo = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            System.out.println(CYAN + logo + RESET);
        } catch (IOException e) {
            System.out.println("Warden");
        }
    }
}