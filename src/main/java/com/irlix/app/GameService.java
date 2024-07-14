package com.irlix.app;

import java.io.IOException;

/**
 * Create by dmitry on 14.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 14.07.2024
 * @project : mvn-app
 * Iterface GameService
 */
public interface GameService {
    void startGame() throws IOException;
    void makeMove(int row, int col);
    boolean isWin(char player);
    void displayResult();
}
