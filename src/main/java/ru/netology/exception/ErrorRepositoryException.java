package ru.netology.exception;

public class ErrorRepositoryException extends RuntimeException {
    public ErrorRepositoryException(String mess) {
        super(mess);
    }
}