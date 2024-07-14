package com.irlix.app;

/**
 * Create by dmitry on 14.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 14.07.2024
 * @project : mvn-app
 * Класс GameBoard
 */
public class GameBoard {
    private char[][] board;

    public GameBoard() {
        this.board = new char[3][3];
    }

    public char[][] getBoard() {
        return board;
    }

    public void setBoard(char[][] board) {
        this.board = board;
    }
}
