package com.irlix.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Create by dmitry on 14.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 14.07.2024
 * @project : mvn-app
 * Класс GameServiceImpl
 */
@Component
public class GameServiceImpl implements GameService {
    private GameBoard gameBoard; // игровая доска
    private char currentPlayer; // текущий игрок
    private boolean gameStop = false; // флаг окончания игры

    /**
     * Конструктор класса GameServiceImpl
     * @param gameBoard доска игры
     */
    @Autowired
    public GameServiceImpl(GameBoard gameBoard) {
        this.gameBoard = gameBoard;
        this.currentPlayer = 'O';
    }

    /**
     * Метод с бесконечным циклом, в котором реализован алгоритм игры
     * @throws IOException исключение ввода-ввода при чтении из потока ввода
     */
    @Override
    public void startGame() throws IOException{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in)); // чтение из потока ввода
        System.out.println("Игра началась!"); // чтение из потока ввода
        System.out.println("Текущий игрок: " + currentPlayer);
        displayResult();

        while (!gameStop) {
            System.out.println("Введите номер строки (от 0 до 2):");
            int row = Integer.parseInt(reader.readLine());

            System.out.println("Введите номер столбца (от 0 до 2):");
            int col = Integer.parseInt(reader.readLine());

            makeMove(row, col); // установить в массив Char[row][col] символ текущего игрока
            displayResult(); // вывод заполнение игровой доски

            if (isWin(currentPlayer)){ // если игрок выиграл
                System.out.println("Игрок: " + currentPlayer + " выиграл!!!");
                break;
            }
            setCurrentPlayer();
        }

        makeClear();
        reader.close();
    }

    /**
     * Метод устанавливает в массив Char[row][col] символ текущего игрока
     * @param row строка
     * @param col столбец
     */
    @Override
    public void makeMove(int row, int col) {
        gameBoard.getBoard()[row][col] = currentPlayer;
    }

    /**
     * Метод очищает массив Char[][]
     */
    public void makeClear() {
        for (char[] row : gameBoard.getBoard()) {
            for (char c : row) {
                c =' ';
            }
        }
    }

    /**
     * Метод выводит заполнение игровой доски
     */
    @Override
    public void displayResult() {
        System.out.println("*******");
        for (char[] row : gameBoard.getBoard()) {
            for (char c : row) {
                System.out.print(" "+c);
            }
            System.out.println();
        }
        System.out.println("*******");
    }

    /**
     * Метод устанавливает текущего игрока
     */
    public void setCurrentPlayer() {
        if (currentPlayer == 'X') {
            currentPlayer = 'O';
            System.out.println("Текущий игрок: " + currentPlayer);
            return;
        }
        if (currentPlayer == 'O') {
            currentPlayer = 'X';
            System.out.println("Текущий игрок: " + currentPlayer);
            return;
        }

    }

    /**
     * Метод проверяет игровую доску для выявления выигрыша у игрока
     * @param player текущий игрок
     * @return флаг выигрыша у игрока
     */
    @Override
    public boolean isWin(char player) {
        // Проверка строк
        for (int i = 0; i < 3; i++) {
            if (gameBoard.getBoard()[i][0] == player && gameBoard.getBoard()[i][1] == player && gameBoard.getBoard()[i][2] == player) {
                return true;
            }
        }

        // Проверка столбцов
        for (int j = 0; j < 3; j++) {
            if (gameBoard.getBoard()[0][j] == player && gameBoard.getBoard()[1][j] == player && gameBoard.getBoard()[2][j] == player) {
                return true;
            }
        }

        // Проверка диагоналей
        if (gameBoard.getBoard()[0][0] == player && gameBoard.getBoard()[1][1] == player && gameBoard.getBoard()[2][2] == player) {
            return true;
        }
        if (gameBoard.getBoard()[0][2] == player && gameBoard.getBoard()[1][1] == player && gameBoard.getBoard()[2][0] == player) {
            return true;
        }

        return false;
    }

}
