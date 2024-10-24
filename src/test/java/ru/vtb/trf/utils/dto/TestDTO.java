package ru.b.q.utils.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class TestDTO {

  private Long id;
  private String name;
  private BigDecimal value;
}
