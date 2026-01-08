package com.akadoblee.sudoku_app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class SudokuGenerator {
    private Random random = new Random();

    /* --- Verifica si un número es válido en una posición --- */
    private boolean isValid(int[][] board, int row, int col, int num) {

        /* --- Verificar fila --- */
        for (int x = 0; x < 9; x++) {

            if (board[row][x] == num) {

                return false;

            }

        }

        /* --- Verificar columna --- */
        for (int x = 0; x < 9; x++) {

            if (board[x][col] == num) {

                return false;

            }

        }

        /* --- Verificar cuadrado de 3x3 celdas --- */
        int startRow = row - row % 3;
        int startCol = col - col % 3;

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i + startRow][j + startCol] == num) {

                    return false;

                }

            }
        }

        return true;
    }

    /* --- Llena el tablero con números aleatorios --- */
    private boolean fillBoard(int[][] board) {

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                if (board[row][col] == 0) {

                    /* --- Crea lista de números del 1 al 9 y se mezcla --- */
                    List<Integer> numbers = new ArrayList<>();
                    for (int i = 1; i <= 9; i++) {

                        numbers.add(i);

                    }

                    Collections.shuffle(numbers, random);

                    /* --- Probar cada número en orden aleatorio --- */
                    for (int num : numbers) {

                        if (isValid(board, row, col, num)) {

                            board[row][col] = num;

                            if (fillBoard(board)) {

                                return true;

                            }

                            board[row][col] = 0;
                        }

                    }

                    return false;

                }

            }

        }

        return true;

    }

    /* --- Genera un tablero completo y válido --- */
    public int[][] generateCompleteBoard() {

        int[][] board = new int[9][9];
        fillBoard(board);
        return board;

    }

    /* --- Crea un tablero jugable quitando números según la dificultad --- */
    public int[][] createPlayableBoard(int[][] completeBoard, String difficulty) {

        /* --- Crear copia del tablero completo --- */
        int[][] playableBoard = new int[9][9];
        for (int i = 0; i < 9; i++) {

            System.arraycopy(completeBoard[i], 0, playableBoard[i], 0, 9);

        }

        /* --- Determinar cuántas celdas vaciar según la dificultad --- */
        int cellsToRemove;
        switch (difficulty) {

            case "Easy":
                cellsToRemove = 40;
                break;

            case "Medium":
                cellsToRemove = 50;
                break;

            case "Hard":
                cellsToRemove = 60;
                break;

            default:
                cellsToRemove = 45;
                break;

        }

        /* --- Vaciar celdas aleatoriamente --- */
        int removed = 0;
        while (removed < cellsToRemove) {

            int row = random.nextInt(9);
            int col = random.nextInt(9);

            /* --- Si la celda no está vacía, se vacía --- */
            if (playableBoard[row][col] != 0) {

                playableBoard[row][col] = 0;
                removed++;

            }

        }

        return playableBoard;
    }

}