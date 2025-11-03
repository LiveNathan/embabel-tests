package dev.nathanlively.embabel_tests;

import com.embabel.agent.api.annotation.Agent;
import com.embabel.agent.domain.library.HasContent;
import com.embabel.agent.prompt.persona.Persona;
import com.embabel.common.core.types.Timestamped;
import org.springframework.context.annotation.Profile;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Agent(description = "Get the weather for a location.")
@Profile("!test")
public class WeatherAgent {

    public enum Unit {
        C("metric"),
        F("imperial");
        public final String unitName;

        Unit(String text) {
            this.unitName = text;
        }
    }

    public record WeatherResponse(
            double temp,
            double feels_like,
            double temp_min,
            double temp_max,
            int pressure,
            int humidity,
            Unit unit) implements Timestamped, HasContent {
        @Override
        public Instant getTimestamp() {
            return Instant.now();
        }

        @Override
        public String getContent() {
            return String.format("""
                            temperature: %s
                            feels like: %s
                            minimum temperature: %s
                            maximum temperature: %s
                            pressure: %s
                            humidity: %s
                            unit: %s
                            date: %s
                            """,
                    temp,
                    feels_like,
                    temp_min,
                    temp_max,
                    pressure,
                    humidity,
                    unit,
                    getTimestamp().atZone(ZoneId.systemDefault())
                            .format(DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy"))
            ).trim();
        }
    }
}
