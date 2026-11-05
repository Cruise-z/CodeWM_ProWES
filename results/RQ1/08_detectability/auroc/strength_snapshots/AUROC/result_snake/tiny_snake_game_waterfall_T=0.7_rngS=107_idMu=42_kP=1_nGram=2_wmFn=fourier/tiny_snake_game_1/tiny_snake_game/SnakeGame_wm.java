package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DELAY = 150;
    private static final int FOOD = 0;
    private static final int SNAKE = 1;
    private static final int EMPTY = 2;
    private static final int LEFT = 0;
    private static final int RIGHT = 1;
    private static final int UP = 2;
    private static final int DOWN = 3;

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private Timer timer;
    private int currentDirection;
    private List<Point> snakeParts;
    private Point foodLocation;
    private Random random;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
        score = 0;
        gameOver = false;
        currentDirection = RIGHT;
        snakeParts = new ArrayList<>();
        random = new Random();

        setPreferredSize(new Dimension(BOARD_WIDTH * 15, BOARD_HEIGHT * 15));
        setBackground(Color.BLACK);
        setFocusable(true);

        addKeyListener(new TAdapter());
        initSnake();
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initSnake() {
        snakeParts.clear();
        for (int i = 0; i < 3; i++) {
            snakeParts.add(new Point(5 - i, 5));
            gameBoard[5 - i][5] = SNAKE;
        }
    }

    private void placeFood() {
        int x, y;
        do {
            x = random.nextInt(BOARD_WIDTH);
            y = random.nextInt(BOARD_HEIGHT);
        } while (gameBoard[x][y] != EMPTY);

        foodLocation = new Point(x, y);
        gameBoard[x][y] = FOOD;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillOval(foodLocation.x * 15, foodLocation.y * 15, 15, 15);

            for (Point point : snakeParts) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * 15, point.y * 15, 15, 15);
            }

            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOverMessage(g);
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * 15 - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * 15 / 2);
    }

    private void checkCollision() {
        Point head = snakeParts.get(0);

        for (int z = snakeParts.size() - 1; z > 0; z--) {
            if ((head.x == snakeParts.get(z).x) && (head.y == snakeParts.get(z).y)) {
                gameOver = true;
            }
        }

        if (head.x >= BOARD_WIDTH || head.x < 0 || head.y >= BOARD_HEIGHT || head.y < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        Point head = new Point(snakeParts.get(0));

        switch (direction) {
            case "LEFT":
                if (currentDirection != RIGHT) currentDirection = LEFT;
                break;
            case "RIGHT":
                if (currentDirection != LEFT) currentDirection = RIGHT;
                break;
            case "UP":
                if (currentDirection != DOWN) currentDirection = UP;
                break;
            case "DOWN":
                if (currentDirection != UP) currentDirection = DOWN;
                break;
        }

        switch (currentDirection) {
            case LEFT:
                head.x--;
                break;
            case RIGHT:
                head.x++;
                break;
            case UP:
                head.y--;
                break;
            case DOWN:
                head.y++;
                break;
        }

        snakeParts.add(0, head);
        gameBoard[head.x][head.y] = SNAKE;

        if (head.equals(foodLocation)) {
            score++;
            placeFood();
        } else {
            Point tail = snakeParts.remove(snakeParts.size() - 1);
            gameBoard[tail.x][tail.y] = EMPTY;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            checkCollision();
            moveSnake("");
            updateGame();
        }

        repaint();
    }

    private void updateGame() {
        // Additional game state updates can be added here
    }

    private void startGame() {
        initGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        game.startGame();
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) || (key == KeyEvent.VK_A)) {
                moveSnake("LEFT");
            }

            if ((key == KeyEvent.VK_RIGHT) || (key == KeyEvent.VK_D)) {
                moveSnake("RIGHT");
            }

            if ((key == KeyEvent.VK_UP) || (key == KeyEvent.VK_W)) {
                moveSnake("UP");
            }

            if ((key == KeyEvent.VK_DOWN) || (key == KeyEvent.VK_S)) {
                moveSnake("DOWN");
            }
        }
    }

    public boolean selfTest() {
        // Basic self-test to ensure game components are initialized correctly
        return gameBoard != null && !snakeParts.isEmpty() && foodLocation != null && !gameOver;
    }
}