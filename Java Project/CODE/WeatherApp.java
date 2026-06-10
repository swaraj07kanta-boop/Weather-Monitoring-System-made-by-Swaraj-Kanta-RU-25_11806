import java.util.Scanner;

class WeatherData {   // NOT public

    private final  double temperature;
    private final double humidity;

    public WeatherData(double temperature, double humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
    }

    public String generateAlert() {
        String alert = "";

        if (temperature > 40)
            alert += "High Temperature Alert ";

        if (temperature < 10)
            alert += "Low Temperature Alert ";

        if (humidity > 80)
            alert += "High Humidity Alert ";

        if (alert.equals(""))
            alert = "Weather is Normal";

        return alert;
    }

    public void displayReport() {
        System.out.println("\nWeather Report");
        System.out.println("Temperature: " + temperature + "°C");
        System.out.println("Humidity: " + humidity + "%");
        System.out.println("Alert: " + generateAlert());
    }
}

public class WeatherApp {   // ONLY this one is public

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter Temperature: ");
            double temp = sc.nextDouble();
            
            System.out.print("Enter Humidity: ");
            double hum = sc.nextDouble();
            
            WeatherData wd = new WeatherData(temp, hum);
            wd.displayReport();
        }
    }
}