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
    private static final int WIDTH = 300;
    private static final int HEIGHT = 300;
    private static final int UNIT_SIZE = 10;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[WIDTH / UNIT_SIZE][HEIGHT / UNIT_SIZE];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction = 'R';
    private Timer timer;
    private Random random;

    public SnakeGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Self-test the game logic
        if (!game.selfTest()) {
            System.err.println("Self-test failed.");
        }
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(WIDTH / UNIT_SIZE / 2, HEIGHT / UNIT_SIZE / 2));
        placeFood();
        score = 0;
        gameOver = false;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(String.valueOf(direction));
            checkCollision();
        }
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            // Draw food
            g.setColor(Color.red);
            g.fillOval(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

            // Draw snake
            for (Point point : snake) {
                g.setColor(Color.green);
                g.fillRect(point.x * UNIT_SIZE, point.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }

            // Display score
            g.setColor(Color.white);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOverScreen(g);
        }
    }

    private void moveSnake(String direction) {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case "U":
                head.y--;
                break;
            case "D":
                head.y++;
                break;
            case "L":
                head.x--;
                break;
            case "R":
                head.x++;
                break;
        }
        snake.add(0, head);
        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    private void placeFood() {
        random = new Random();
        int x, y;
        do {
            x = random.nextInt(WIDTH / UNIT_SIZE);
            y = random.nextInt(HEIGHT / UNIT_SIZE);
        } while (isSnakeOnPosition(x, y));
        food = new Point(x, y);
    }

    private boolean isSnakeOnPosition(int x, int y) {
        for (Point point : snake) {
            if (point.x == x && point.y == y) {
                return true;
            }
        }
        return false;
    }

    private void checkCollision() {
        // Head touches body
        Point head = snake.get(0);
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                break;
            }
        }

        // Head touches left border
        if (head.x < 0) {
            gameOver = true;
        }

        // Head touches right border
        if (head.x >= WIDTH / UNIT_SIZE) {
            gameOver = true;
        }

        // Head touches top border
        if (head.y < 0) {
            gameOver = true;
        }

        // Head touches bottom border
        if (head.y >= HEIGHT / UNIT_SIZE) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void gameOverScreen(Graphics g) {
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics1.stringWidth("Game Over")) / 2, HEIGHT / 2);

        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 20));
        FontMetrics metrics2 = getFontMetrics(g.getFont());
        g.drawString("Press R to restart", (WIDTH - metrics2.stringWidth("Press R to restart")) / 2, HEIGHT / 2 + g.getFont().getSize());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        renderGame();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if (direction != 'R') {
                        direction = 'L';
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (direction != 'L') {
                        direction = 'R';
                    }
                    break;
                case KeyEvent.VK_UP:
                    if (direction != 'D') {
                        direction = 'U';
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (direction != 'U') {
                        direction = 'D';
                    }
                    break;
                case KeyEvent.VK_R:
                    if (gameOver) {
                        startGame();
                    }
                    break;
            }
        }
    }

    public boolean selfTest() {
        // Initialize game for testing
        startGame();

        // Test initial state
        if (snake.size() != 1 || score != 0 || gameOver) {
            return false;
        }

        // Test moving snake
        moveSnake("R");
        if (snake.size() != 2 || !snake.get(0).equals(new Point(WIDTH / UNIT_SIZE / 2 + 1, HEIGHT / UNIT_SIZE / 2))) {
            return false;
        }

        // Test placing food
        placeFood();
        if (food == null) {
            return false;
        }

        // Test collision with wall
        for (int i = 0; i < WIDTH / UNIT_SIZE + 1; i++) {
            moveSnake("R");
        }
        if (!gameOver) {
            return false;
        }

        // Reset game for next test
        startGame();
        gameOver = false;

        // Test collision with self
        moveSnake("R");
        moveSnake("R");
        moveSnake("D");
        moveSnake("D");
        moveSnake("L");
        moveSnake("U");
        if (!gameOver) {
            return false;
        }

        return true;
    }
}