
public class ApiKeyPrinter {
    // Instance attribute
    private String API_KEY="12345-ABCDE";

    // Constructor to initialize the API_KEY
    public ApiKeyPrinter(String apiKey) {
        this.API_KEY = apiKey;
    }

    // Method to print the API_KEY
    public void printApiKey() {
        System.out.println("API_KEY: " + API_KEY);
    }

    // Main method
    public static void main(String[] args) {
        // Create an instance of ApiKeyPrinter with a sample API key
        ApiKeyPrinter printer = new ApiKeyPrinter("12345-ABCDE");
        
        // Print the API key
        printer.printApiKey();
    }
}
