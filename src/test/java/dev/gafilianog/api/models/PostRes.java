package dev.gafilianog.api.models;

/*
 * @author Gafiliano Gapili
 * @created 06/06/2026 - 20.37
 * @project seed-automation-test
 */


public record PostRes(
    String title,
    String body,
    int userId,
    Integer id
) {}
