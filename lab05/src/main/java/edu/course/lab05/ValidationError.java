package edu.course.lab05;

public record ValidationError(int lineNumber, String field, String message) {}
