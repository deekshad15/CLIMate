import java.time.LocalDate;

/** Stores one day's forecast for CLIMate. */
public class DailyForecast {
    private final LocalDate date;
    private final double highTemperature;
    private final double lowTemperature;
    private final String conditions;

    public DailyForecast(LocalDate date, double highTemperature, double lowTemperature,
                         String conditions) {
        this.date = date;
        this.highTemperature = highTemperature;
        this.lowTemperature = lowTemperature;
        this.conditions = conditions;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getHighTemperature() {
        return highTemperature;
    }

    public double getLowTemperature() {
        return lowTemperature;
    }

    public String getConditions() {
        return conditions;
    }
}
