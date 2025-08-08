import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONObject; // You'll need org.json library

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Get user input
        System.out.print("Enter base currency (e.g., USD): ");
        String baseCurrency = sc.nextLine().toUpperCase();

        System.out.print("Enter target currency (e.g., INR): ");
        String targetCurrency = sc.nextLine().toUpperCase();

        System.out.print("Enter amount to convert: ");
        double amount = sc.nextDouble();

        try {
            // Step 2: Fetch exchange rates from API
            String urlStr = "https://api.exchangerate-api.com/v4/latest/" + baseCurrency;
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // Step 3: Parse JSON response
            JSONObject json = new JSONObject(response.toString());
            double exchangeRate = json.getJSONObject("rates").getDouble(targetCurrency);

            // Step 4: Convert currency
            double convertedAmount = amount * exchangeRate;

            // Step 5: Display result
            System.out.println(amount + " " + baseCurrency + " = " + convertedAmount + " " + targetCurrency);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
