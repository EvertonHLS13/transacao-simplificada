package com.javanauta.transacao_simplificada.controller.dto;

import java.math.BigDecimal;

public record TransacaoDTO(BigDecimal value, Long payer, Long payee) {
}
