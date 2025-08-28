package com.example.demo.converters;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.text.Normalizer;
import java.time.DayOfWeek;
import java.util.Locale;

@Converter(autoApply = true)
public class DiaDeLaSemanaAtributeConverter implements AttributeConverter<DayOfWeek, String> {

  @Override
  public String convertToDatabaseColumn(DayOfWeek dayOfWeek) {
    if (dayOfWeek == null) return null;

    return switch (dayOfWeek) {
      case MONDAY -> "Lunes";
      case TUESDAY -> "Martes";
      case WEDNESDAY -> "Miércoles";
      case THURSDAY -> "Jueves";
      case FRIDAY -> "Viernes";
      case SATURDAY -> "Sábado";
      case SUNDAY -> "Domingo";
    };
  }

  @Override
  public DayOfWeek convertToEntityAttribute(String s) {
    if (s == null || s.isBlank()) return null;

    String key = normalize(s);
    return switch (key) {
      case "lunes" -> DayOfWeek.MONDAY;
      case "martes" -> DayOfWeek.TUESDAY;
      case "miercoles" -> DayOfWeek.WEDNESDAY; // sin tilde tras normalizar
      case "jueves" -> DayOfWeek.THURSDAY;
      case "viernes" -> DayOfWeek.FRIDAY;
      case "sabado" -> DayOfWeek.SATURDAY;
      case "domingo" -> DayOfWeek.SUNDAY;
      default -> throw new IllegalArgumentException("Valor de día no reconocido: " + s);
    };
  }

  private String normalize(String input) {
    // Quita acentos/diacríticos y pasa a minúscula
    String n = Normalizer.normalize(input, Normalizer.Form.NFD);
    return n.replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
        .toLowerCase(Locale.ROOT)
        .trim();
  }
}
