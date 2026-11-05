package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int SCALE = 20;
    private static final int DELAY = 150;
    private static final int MAX_POINTS = BOARD_WIDTH * BOARD_HEIGHT;

    private final int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private int snakeLength;
    private int[] snakeX = new int[MAX_POINTS];
    private int[] snakeY = new int[MAX_POINTS];
    private int foodX;
    private int foodY;
    private char direction = 'R';
    private Timer timer;
    private Random random;

    public SnakeGame() {
        this.gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        this.score = 0;
        this.gameOver = false;
        this.snakeLength = 3;
        this.random = new Random();
        initGame();
    }

    private void initGame() {
        for (int i = 0; i < snakeLength; i++) {
            snakeX[i] = 50 - i * 10;
            snakeY[i] = 50;
        }
        placeFood();
        setFocusable(true);
        addKeyListener(new TAdapter());
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillOval(foodX, foodY, SCALE, SCALE);

            for (int z = 0; z < snakeLength; z++) {
                if (z == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[z], snakeY[z], SCALE, SCALE);
            }

            Toolkit.getDefaultToolkit().sync();

        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * SCALE - metr.stringWidth(msg)) / 2, (BOARD_HEIGHT * SCALE) / 2);
    }

    private void checkCollision() {
        for (int z = snakeLength; z > 0; z--) {
            if ((z > 4) && (snakeX[0] == snakeX[z]) && (snakeY[0] == snakeY[z])) {
                gameOver = true;
            }
        }

        if (snakeY[0] >= BOARD_HEIGHT * SCALE) {
            gameOver = true;
        }

        if (snakeY[0] < 0) {
            gameOver = true;
        }

        if (snakeX[0] >= BOARD_WIDTH * SCALE) {
            gameOver = true;
        }

        if (snakeX[0] < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        for (int z = snakeLength; z > 0; z--) {
            snakeX[z] = snakeX[(z - 1)];
            snakeY[z] = snakeY[(z - 1)];
        }

        switch (direction) {
            case "U":
                snakeY[0] -= SCALE;
                break;
            case "D":
                snakeY[0] += SCALE;
                break;
            case "L":
                snakeX[0] -= SCALE;
                break;
            case "R":
                snakeX[0] += SCALE;
                break;
        }
    }

    private void placeFood() {
        int r = (int) (random.nextDouble() * BOARD_WIDTH);
        foodX = ((r * SCALE));

        r = (int) (random.nextDouble() * BOARD_HEIGHT);
        foodY = ((r * SCALE));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            checkApple();
            checkCollision();
            moveSnake(String.valueOf(direction));
        }
        repaint();
    }

    private void checkApple() {
        if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {

            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!direction.equals("R"))) {
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (!direction.equals("L"))) {
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (!direction.equals("D"))) {
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (!direction.equals("U"))) {
                direction = 'D';
            }
        }
    }

    public void startGame() {
        // Entry point to start the game
        JFrame frame = new JFrame("Snake Game");
        frame.add(this);
        frame.setBackground(Color.black);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * SCALE, BOARD_HEIGHT * SCALE);
        frame.setVisible(true);
    }

    public void updateGame() {
        // Update game state
        checkApple();
        checkCollision();
        moveSnake(String.valueOf(direction));
    }

    public void renderGame() {
        // Render the game board
        repaint();
    }

    public void checkCollision() {
        // Check for collisions with walls or itself
        for (int z = snakeLength; z > 0; z--) {
            if ((z > 4) && (snakeX[0] == snakeX[z]) && (snakeY[0] == snakeY[z])) {
                gameOver = true;
            }
        }

        if (snakeY[0] >= BOARD_HEIGHT * SCALE) {
            gameOver = true;
        }

        if (snakeY[0] < 0) {
            gameOver = true;
        }

        if (snakeX[0] >= BOARD_WIDTH * SCALE) {
            gameOver = true;
        }

        if (snakeX[0] < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        // Move the snake in the specified direction
        for (int z = snakeLength; z > 0; z--) {
            snakeX[z] = snakeX[(z - 1)];
            snakeY[z] = snakeY[(z - 1)];
        }

        switch (direction) {
            case "U":
                snakeY[0] -= SCALE;
                break;
            case "D":
                snakeY[0] += SCALE;
                break;
            case "L":
                snakeX[0] -= SCALE;
                break;
            case "R":
                snakeX[0] += SCALE;
                break;
        }
    }

    public void placeFood() {
        // Place food at a random location
        int r = (int) (random.nextDouble() * BOARD_WIDTH);
        foodX = ((r * SCALE));

        r = (int) (random.nextDouble() * BOARD_HEIGHT);
        foodY = ((r * SCALE));
    }

    public boolean selfTest() {
        // Self-test mechanism
        // This is a basic self-test that checks if the snake can move and grow
        // when it eats food placed at the initial position.
        placeFood();
        foodX = snakeX[0];
        foodY = snakeY[0];

        updateGame();
        return snakeLength == 4;
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.startGame();
            System.out.println("Self-test passed: " + game.selfTest());
        });
    }
}