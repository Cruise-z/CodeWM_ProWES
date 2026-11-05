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

        // Run self-test
        if (!game.selfTest()) {
            System.err.println("Self-test failed!");
            System.exit(1);
        }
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
            moveSnake(String.valueOf(direction));
            checkCollision();
            if (snake.get(0).equals(food)) {
                score++;
                placeFood();
            }
        }
    }

    public void renderGame() {
        if (running) {
            Graphics g = this.getGraphics();
            g.setColor(Color.RED);
            g.fillRect(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * UNIT_SIZE, point.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }
            g.dispose();
        } else {
            gameOver();
        }
    }

    public void checkCollision() {
        // Check head collision with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                running = false;
            }
        }
        // Check head collision with wall
        if (snake.get(0).x < 0 || snake.get(0).x >= WIDTH / UNIT_SIZE ||
            snake.get(0).y < 0 || snake.get(0).y >= HEIGHT / UNIT_SIZE) {
            running = false;
        }
        if (!running) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        Point head = snake.get(0);
        Point newHead = new Point(head);

        switch (direction) {
            case "U":
                newHead.y--;
                break;
            case "D":
                newHead.y++;
                break;
            case "L":
                newHead.x--;
                break;
            case "R":
                newHead.x++;
                break;
        }

        snake.add(0, newHead);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        int x, y;
        do {
            x = random.nextInt(WIDTH / UNIT_SIZE);
            y = random.nextInt(HEIGHT / UNIT_SIZE);
        } while (snake.contains(new Point(x, y)));
        food = new Point(x, y);
    }

    public boolean selfTest() {
        // Simple self-test to check basic functionality
        startGame();
        if (!running) return false;
        moveSnake("R");
        moveSnake("R");
        moveSnake("U");
        moveSnake("U");
        checkCollision();
        if (running && score == 0) return false;
        moveSnake("L");
        checkCollision();
        return !running;
    }

    public void gameOver() {
        Graphics g = getGraphics();
        g.setColor(Color.RED);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);
        g.dispose();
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