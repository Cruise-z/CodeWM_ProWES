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
    private int score;
    private boolean gameOver;
    private final Timer timer;
    private final Random random;
    private final List<Point> snake;
    private Point food;
    private char direction;
    private boolean running;

    public SnakeGame() {
        this.random = new Random();
        this.snake = new ArrayList<>();
        this.direction = 'R';
        this.score = 0;
        this.gameOver = false;
        this.running = false;

        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        startGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(WIDTH / 2 / UNIT_SIZE, HEIGHT / 2 / UNIT_SIZE));
        placeFood();
        running = true;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void updateGame() {
        if (running) {
            moveSnake();
            checkCollision();
            checkFood();
        }
    }

    public void renderGame(Graphics g) {
        if (running) {
            drawFood(g);
            drawSnake(g);
            g.setColor(Color.red);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
    }

    private void drawSnake(Graphics g) {
        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x * UNIT_SIZE, point.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
        }
    }

    private void moveSnake() {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case 'U':
                head.y--;
                break;
            case 'D':
                head.y++;
                break;
            case 'L':
                head.x--;
                break;
            case 'R':
                head.x++;
                break;
        }
        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    private void checkCollision() {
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
        if (snake.get(0).x >= WIDTH / UNIT_SIZE) {
            running = false;
        }
        // Check if head touches top border
        if (snake.get(0).y < 0) {
            running = false;
        }
        // Check if head touches bottom border
        if (snake.get(0).y >= HEIGHT / UNIT_SIZE) {
            running = false;
        }
        if (!running) {
            timer.stop();
        }
    }

    private void checkFood() {
        if (snake.get(0).equals(food)) {
            score += 10;
            snake.add(new Point(-1, -1)); // Add a new segment to the snake
            placeFood();
        }
    }

    private void placeFood() {
        int x = random.nextInt(WIDTH / UNIT_SIZE);
        int y = random.nextInt(HEIGHT / UNIT_SIZE);
        food = new Point(x, y);
        // Ensure food does not spawn on the snake
        while (snake.contains(food)) {
            x = random.nextInt(WIDTH / UNIT_SIZE);
            y = random.nextInt(HEIGHT / UNIT_SIZE);
            food = new Point(x, y);
        }
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
        }
        repaint();
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                if (this.direction != 'D') {
                    this.direction = 'U';
                }
                break;
            case "DOWN":
                if (this.direction != 'U') {
                    this.direction = 'D';
                }
                break;
            case "LEFT":
                if (this.direction != 'R') {
                    this.direction = 'L';
                }
                break;
            case "RIGHT":
                if (this.direction != 'L') {
                    this.direction = 'R';
                }
                break;
        }
    }

    public boolean selfTest() {
        // Simple test to check if the snake moves correctly
        startGame();
        moveSnake("RIGHT");
        updateGame();
        return snake.get(0).x == 1 && snake.get(0).y == HEIGHT / 2 / UNIT_SIZE;
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    moveSnake("LEFT");
                    break;
                case KeyEvent.VK_RIGHT:
                    moveSnake("RIGHT");
                    break;
                case KeyEvent.VK_UP:
                    moveSnake("UP");
                    break;
                case KeyEvent.VK_DOWN:
                    moveSnake("DOWN");
                    break;
            }
        }
    }
}