package com.akadoblee.sudoku_app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import java.util.Random;

public class BoardView extends View {

    /* --- Atributos --- */
    private int[][] board = new int[9][9]; /* --- Tablero actual con números fijos --- */
    private int[][] solution = new int[9][9]; /* --- Solución completa --- */
    private int[][] userInput = new int[9][9]; /* --- Números ingresados por el usuario --- */
    private boolean[][] isFixed = new boolean[9][9]; /* --- Celdas que no se pueden modificar --- */
    private boolean[][] errors = new boolean[9][9]; /* --- Celdas con errores --- */
    private int selectedRow = -1; /* --- Fila seleccionada --- */
    private int selectedCol = -1; /* --- Columna seleccionada --- */
    private Paint gridPaint, cellPaint, textPaint, selectedPaint, errorPaint, fixedPaint;
    private float cellSize;
    private String difficulty = "Easy";
    private Random random = new Random();
    private SudokuGenerator generator = new SudokuGenerator();

    /* --- Constructor --- */
    public BoardView(Context context, AttributeSet attrs) {

        super(context, attrs);
        init();

    }

    private void init() {

        /* --- Formato de la cuadrícula --- */
        gridPaint = new Paint();
        gridPaint.setColor(Color.parseColor("#8892B0"));
        gridPaint.setStyle(Paint.Style.STROKE);
        gridPaint.setStrokeWidth(2);

        /* --- Formato para celdas normales --- */
        cellPaint = new Paint();
        cellPaint.setColor(Color.parseColor("#331E2442"));
        cellPaint.setStyle(Paint.Style.FILL);

        /* --- Formato para celdas seleccionadas --- */
        selectedPaint = new Paint();
        selectedPaint.setColor(Color.parseColor("#445B89FF"));
        selectedPaint.setStyle(Paint.Style.FILL);

        /* --- Formato para celdas con errores --- */
        errorPaint = new Paint();
        errorPaint.setColor(Color.parseColor("#44FF6B9D"));
        errorPaint.setStyle(Paint.Style.FILL);

        /* --- Formato para números fijos / pistas (más oscuros) --- */
        fixedPaint = new Paint();
        fixedPaint.setColor(Color.parseColor("#FFFFFF"));
        fixedPaint.setTextSize(40);
        fixedPaint.setTextAlign(Paint.Align.CENTER);
        fixedPaint.setAntiAlias(true);
        fixedPaint.setFakeBoldText(true);
        fixedPaint.setShadowLayer(4f, 0f, 0f, Color.parseColor("#AA000000"));

        /* --- Formato para texto de usuario --- */
        textPaint = new Paint();
        textPaint.setColor(Color.parseColor("#64B5F6"));
        textPaint.setTextSize(40);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setAntiAlias(true);
        textPaint.setShadowLayer(4, 0, 2, Color.parseColor("#445B89FF"));
    }

    /* --- Establecer la dificultad del juego --- */
    public void setDifficulty(String difficulty) {

        this.difficulty = difficulty;

    }

    /* --- Generar un nuevo tablero --- */
    public void generateNewBoard() {

        /* --- Generar UN SOLO tablero completo --- */
        int[][] completeBoard = generator.generateCompleteBoard();

        /* --- Crear tablero jugable a partir de ESE MISMO tablero completo --- */
        int[][] playableBoard = generator.createPlayableBoard(completeBoard, difficulty);

        /* --- Copiar a las matrices --- */
        for (int i = 0; i < 9; i++) {

            System.arraycopy(playableBoard[i], 0, board[i], 0, 9);
            System.arraycopy(completeBoard[i], 0, solution[i], 0, 9);

        }

        /* --- Marcar celdas fijas (las que tienen número inicial) --- */
        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {

                isFixed[i][j] = (board[i][j] != 0);
                userInput[i][j] = 0;
                errors[i][j] = false;

            }

        }

        /* --- Imprimir solución completa en terminal --- */
        printSolutionToTerminal();

        /* --- Redibujar vista --- */
        invalidate();
    }

    /* --- Imprimir la solución en el terminal --- */
    private void printSolutionToTerminal() {

        System.out.println("=== SOLUCIÓN DEL SUDOKU ===");
        System.out.println("Dificultad: " + difficulty);
        System.out.println("Tablero completo (solución):");

        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {

                System.out.print(solution[i][j] + " ");

                if ((j + 1) % 3 == 0 && j < 8)
                    System.out.print("| ");

            }

            System.out.println();

            if ((i + 1) % 3 == 0 && i < 8)
                System.out.println("------+-------+------");
        }

        System.out.println("===========================\n");
    }

    /* --- Redibujar la vista --- */
    @Override
    protected void onDraw(Canvas canvas) {

        super.onDraw(canvas);
        if (board == null)
            return;

        calculateCellSize();

        int totalWidth = getWidth();
        int totalHeight = getHeight();
        float boardSize = 9 * cellSize;

        float offsetX = (totalWidth - boardSize) / 2;
        float offsetY = (totalHeight - boardSize) / 2;

        canvas.save();
        canvas.translate(offsetX, offsetY);

        drawCells(canvas);
        drawGrid(canvas);
        drawNumbers(canvas);

        canvas.restore();

    }

    /* --- Definir el tamaño de cada celda --- */
    private void calculateCellSize() {

        int width = getWidth();
        int height = getHeight();
        int minDimension = Math.min(width, height);
        cellSize = minDimension / 10f;

    }

    /* --- Dibujar las celdas --- */
    private void drawCells(Canvas canvas) {

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                float left = col * cellSize;
                float top = row * cellSize;
                float right = left + cellSize;
                float bottom = top + cellSize;

                /* --- Determinar qué color usar --- */
                if (row == selectedRow && col == selectedCol) {

                    canvas.drawRect(left, top, right, bottom, selectedPaint);

                } else if (errors[row][col] && !difficulty.equals("Hard")) {

                    canvas.drawRect(left, top, right, bottom, errorPaint);

                } else {

                    canvas.drawRect(left, top, right, bottom, cellPaint);

                }

            }

        }

    }

    /* --- Dibujar las líneas de la cuadrícula --- */
    private void drawGrid(Canvas canvas) {

        gridPaint.setStrokeWidth(2);
        for (int i = 0; i <= 9; i++) {

            canvas.drawLine(i * cellSize, 0, i * cellSize, 9 * cellSize, gridPaint);
            canvas.drawLine(0, i * cellSize, 9 * cellSize, i * cellSize, gridPaint);

        }

        gridPaint.setStrokeWidth(4);
        for (int i = 0; i <= 3; i++) {

            canvas.drawLine(i * 3 * cellSize, 0, i * 3 * cellSize, 9 * cellSize, gridPaint);
            canvas.drawLine(0, i * 3 * cellSize, 9 * cellSize, i * 3 * cellSize, gridPaint);

        }

    }

    /* --- Dibujar los números en el tablero --- */
    private void drawNumbers(Canvas canvas) {

        textPaint.setTextSize(cellSize * 0.6f);
        fixedPaint.setTextSize(cellSize * 0.6f);

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                float x = col * cellSize + cellSize / 2;
                float y = row * cellSize + cellSize / 2 - ((textPaint.descent() + textPaint.ascent()) / 2);

                int cellValue = getCellValue(row, col);

                if (cellValue != 0) {

                    if (isFixed[row][col]) {

                        canvas.drawText(String.valueOf(cellValue), x, y, fixedPaint);

                    } else {

                        canvas.drawText(String.valueOf(cellValue), x, y, textPaint);

                    }

                }

            }

        }

    }

    /* --- Manejar toques en el tablero --- */
    @Override
    public boolean onTouchEvent(MotionEvent event) {

        if (event.getAction() == MotionEvent.ACTION_DOWN) {

            int totalWidth = getWidth();
            int totalHeight = getHeight();
            float boardSize = 9 * cellSize;

            float offsetX = (totalWidth - boardSize) / 2;
            float offsetY = (totalHeight - boardSize) / 2;

            float touchX = event.getX() - offsetX;
            float touchY = event.getY() - offsetY;

            if (touchX >= 0 && touchX <= boardSize && touchY >= 0 && touchY <= boardSize) {

                int row = (int) (touchY / cellSize);
                int col = (int) (touchX / cellSize);

                if (row >= 0 && row < 9 && col >= 0 && col < 9) {

                    selectedRow = row;
                    selectedCol = col;
                    invalidate();
                    return true;

                }

            }

        }

        return super.onTouchEvent(event);

    }

    /* --- Establecer un número en la celda seleccionada --- */
    public void setNumber(int number) {

        if (selectedRow != -1 && selectedCol != -1 && !isFixed[selectedRow][selectedCol]) {

            userInput[selectedRow][selectedCol] = number;

            if (!difficulty.equals("Hard")) {

                checkForErrors();

            }

            invalidate();

        }

    }

    /* --- Obtener el valor actual de una celda --- */
    private int getCellValue(int row, int col) {

        if (isFixed[row][col]) {

            return board[row][col];

        } else {

            return userInput[row][col];

        }

    }

    /* --- Verificar si hay errores en el tablero --- */
    private void checkForErrors() {
        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {

                errors[i][j] = false;

            }
        }

        if (difficulty.equals("Hard"))
            return;

        /* --- Verificar duplicados en filas --- */
        for (int row = 0; row < 9; row++) {

            for (int col1 = 0; col1 < 9; col1++) {

                int num1 = getCellValue(row, col1);
                if (num1 != 0) {

                    for (int col2 = col1 + 1; col2 < 9; col2++) {

                        int num2 = getCellValue(row, col2);
                        if (num1 == num2) {

                            errors[row][col1] = true;
                            errors[row][col2] = true;

                        }

                    }

                }

            }

        }

        /* --- Verificar duplicados en columnas --- */
        for (int col = 0; col < 9; col++) {

            for (int row1 = 0; row1 < 9; row1++) {

                int num1 = getCellValue(row1, col);
                if (num1 != 0) {

                    for (int row2 = row1 + 1; row2 < 9; row2++) {
                        int num2 = getCellValue(row2, col);

                        if (num1 == num2) {

                            errors[row1][col] = true;
                            errors[row2][col] = true;

                        }

                    }

                }

            }

        }

        /* --- Verificar duplicados en bloques 3x3 --- */
        for (int blockRow = 0; blockRow < 3; blockRow++) {

            for (int blockCol = 0; blockCol < 3; blockCol++) {

                for (int i = 0; i < 9; i++) {

                    int row1 = blockRow * 3 + i / 3;
                    int col1 = blockCol * 3 + i % 3;
                    int num1 = getCellValue(row1, col1);

                    if (num1 != 0) {

                        for (int j = i + 1; j < 9; j++) {

                            int row2 = blockRow * 3 + j / 3;
                            int col2 = blockCol * 3 + j % 3;
                            int num2 = getCellValue(row2, col2);

                            if (num1 == num2) {

                                errors[row1][col1] = true;
                                errors[row2][col2] = true;

                            }

                        }

                    }

                }

            }

        }

    }

    /* --- Verificar si el tablero está completo --- */
    public boolean isBoardComplete() {

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                if (getCellValue(row, col) == 0) {

                    return false;
                }

            }

        }

        return true;

    }

    /* --- Verificar si la solución es correcta --- */
    public boolean checkSolution() {

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                if (getCellValue(row, col) != solution[row][col]) {

                    return false;

                }

            }

        }

        return true;

    }

    /* --- Usar una pista (solo en modo fácil) --- */
    public boolean useHint() {

        if (selectedRow != -1 && selectedCol != -1 && !isFixed[selectedRow][selectedCol]
                && userInput[selectedRow][selectedCol] == 0) {

            userInput[selectedRow][selectedCol] = solution[selectedRow][selectedCol];
            invalidate();
            return true;

        }

        return false;
    }

    /*
     * --- Obtener la solución (esto no tiene nada que ver con el flujo de la
     * aplicación, es para mi) ---
     */
    public int[][] getSolution() {

        return solution;

    }

}