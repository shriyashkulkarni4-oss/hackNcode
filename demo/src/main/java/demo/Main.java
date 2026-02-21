package demo;

import java.util.concurrent.ExecutionException;

import demo.View.Loading_Page;
import javafx.application.Application;

public class Main {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        
        Application.launch(Loading_Page.class, args);
    }
}