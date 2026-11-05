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

public class SnakeGame {
    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;
    private static final int DELAY = 150;
    private static final int FOOD_INITIAL_X = 10;
    private static final int FOOD_INITIAL_Y = 10;
    private static final int INITIAL_SNAKE_SIZE = 3;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score = 0;
    private boolean gameOver = false;
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private Direction direction = Direction.RIGHT;
    private Timer timer;
    private final Random random = new Random();
    private final JFrame frame = new JFrame("Snake Game");
    private final JPanel panel = new JPanel();

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.startGame();
        });
    }

    public void startGame() {
        initializeSnake();
        placeFood();
        addKeyListener(new TAdapter());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel);
        frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                checkCollision();
                if (gameOver) {
                    timer.stop();
                }
            }
        });
        timer.start();
    }

    private void initializeSnake() {
        snake.clear();
        for (int i = 0; i < INITIAL_SNAKE_SIZE; i++) {
            snake.add(new Point(INITIAL_SNAKE_SIZE - i - 1, 0));
        }
    }

    public void updateGame() {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case UP:
                head.y--;
                break;
            case DOWN:
                head.y++;
                break;
            case LEFT:
                head.x--;
                break;
            case RIGHT:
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

    public void renderGame() {
        Graphics g = panel.getGraphics();
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, BOARD_WIDTH * 20, BOARD_HEIGHT * 20);

        g.setColor(Color.RED);
        g.fillOval(food.x * 20, food.y * 20, 20, 20);

        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x * 20, point.y * 20, 20, 20);
        }

        g.dispose();
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
    }

    public void moveSnake(String direction) {
        switch (direction.toUpperCase()) {
            case "UP":
                if (this.direction != Direction.DOWN) this.direction = Direction.UP;
                break;
            case "DOWN":
                if (this.direction != Direction.UP) this.direction = Direction.DOWN;
                break;
            case "LEFT":
                if (this.direction != Direction.RIGHT) this.direction = Direction.LEFT;
                break;
            case "RIGHT":
                if (this.direction != Direction.LEFT) this.direction = Direction.RIGHT;
                break;
        }
    }

    public void placeFood() {
        int x, y;
        do {
            x = random.nextInt(BOARD_WIDTH);
            y = random.nextInt(BOARD_HEIGHT);
            food = new Point(x, y);
        } while (snake.contains(food));
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initializeSnake();
        placeFood();
        moveSnake("RIGHT");
        updateGame();
        return !snake.isEmpty() && !gameOver;
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();
            if (key == KeyEvent.VK_UP) {
                moveSnake("UP");
            } else if (key == KeyEvent.VK_DOWN) {
                moveSnake("DOWN");
            } else if (key == KeyEvent.VK_LEFT) {
                moveSnake("LEFT");
            } else if (key == KeyEvent.VK_RIGHT) {
                moveSnake("RIGHT");
            }
        }
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}