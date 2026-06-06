package dev.gafilianog.api.models;

/*
 * @author Gafiliano Gapili
 * @created 06/06/2026 - 20.20
 * @project seed-automation-test
 */


public record PostReq(
    String title,
    String body,
    int userId
) {}