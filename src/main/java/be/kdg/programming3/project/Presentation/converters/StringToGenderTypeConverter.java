package be.kdg.programming3.project.Presentation.converters;


import be.kdg.programming3.project.Domain.Gender;
import org.springframework.core.convert.converter.Converter;
import org.springframework.core.convert.converter.Converter;

@org.springframework.stereotype.Component
public class StringToGenderTypeConverter implements Converter<String, Gender> {
    @Override
    public Gender convert(String source) {
        return switch (source.substring(0,Math.min(source.length(),1)).toUpperCase()) {
            case "M" -> Gender.MALE;
            case "F" -> Gender.FEMALE;
            default -> Gender.X;
        };
    }
}
