package com.codewithangel.taskmanager.exceptions;

public class TaskNotFound extends RuntimeException {
    private int number;
    public TaskNotFound(String message, int number) {
        super( String.format("%s %d", message, number) );
    }

}
