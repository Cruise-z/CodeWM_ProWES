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

    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private int score;
    private boolean gameOver;
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private char direction = 'R';
    private boolean running = false;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.startGame();
    }

    public SnakeGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
    }

    public void startGame() {
        running = true;
        random = new Random();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void updateGame() {
        if (running) {
            moveSnake();
            checkCollision();
            placeFood();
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
        if (running) {
            // Draw food
            g.setColor(Color.red);
            g.fillOval(food.x, food.y, UNIT_SIZE, UNIT_SIZE);

            // Draw snake
            for (Point point : snake) {
                g.setColor(Color.green);
                g.fillRect(point.x, point.y, UNIT_SIZE, UNIT_SIZE);
            }

            // Display score
            g.setColor(Color.white);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    public void checkCollision() {
        // Check if head collides with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                running = false;
            }
        }

        // Check if head touches left border
        if (snake.get(0).x < 0) {
            running = false;
        }

        // Check if head touches right border
        if (snake.get(0).x >= WIDTH) {
            running = false;
        }

        // Check if head touches top border
        if (snake.get(0).y < 0) {
            running = false;
        }

        // Check if head touches bottom border
        if (snake.get(0).y >= HEIGHT) {
            running = false;
        }

        if (!running) {
            timer.stop();
        }
    }

    public void moveSnake() {
        for (int i = snake.size(); i > 0; i--) {
            snake.set(i, snake.get(i - 1));
        }

        switch (direction) {
            case 'U':
                snake.get(0).y -= UNIT_SIZE;
                break;
            case 'D':
                snake.get(0).y += UNIT_SIZE;
                break;
            case 'L':
                snake.get(0).x -= UNIT_SIZE;
                break;
            case 'R':
                snake.get(0).x += UNIT_SIZE;
                break;
        }
    }

    public void placeFood() {
        if (food == null || !running) {
            int x = random.nextInt((int) (WIDTH / UNIT_SIZE)) * UNIT_SIZE;
            int y = random.nextInt((int) (HEIGHT / UNIT_SIZE)) * UNIT_SIZE;
            food = new Point(x, y);
        }

        if (snake.get(0).equals(food)) {
            snake.add(new Point(-UNIT_SIZE, -UNIT_SIZE)); // Add a segment to the snake
            score++;
            food = null; // Reset food position
        }
    }

    public void selfTest() {
        // Simple self-test to ensure basic functionality
        initializeGame();
        moveSnake();
        assert snake.size() == 3 : "Snake size should be 3 after initialization and one move";
        assert score == 0 : "Score should be 0 initially";

        placeFood();
        assert food != null : "Food should be placed";

        checkCollision();
        assert running : "Game should not be over after initial setup";

        System.out.println("Self-test passed.");
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);
    }

    private void initializeGame() {
        snake.clear();
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        snake.add(new Point(WIDTH / 2 - UNIT_SIZE, HEIGHT / 2));
        snake.add(new Point(WIDTH / 2 - 2 * UNIT_SIZE, HEIGHT / 2));

        score = 0;
        direction = 'R';
        running = true;
        food = null;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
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
            }
        }
    }
}