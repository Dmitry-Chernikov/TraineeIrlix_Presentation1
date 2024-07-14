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

    /**
     * Конструктор GameBoard создаёт новый GameBoard и заполняет его содержимым
     */
    public GameBoard() {
        this.board = new char[3][3];
    }

    /**
     * Возвращает содержимое GameBoard
     * @return содержимое GameBoard в виде массива  char[][]
     */
    public char[][] getBoard() {
        return board;
    }

    /**
     * Устанавливает содержимое GameBoard в массив char[][]
     * @param board
     */
    public void setBoard(char[][] board) {
        this.board = board;
    }
}
