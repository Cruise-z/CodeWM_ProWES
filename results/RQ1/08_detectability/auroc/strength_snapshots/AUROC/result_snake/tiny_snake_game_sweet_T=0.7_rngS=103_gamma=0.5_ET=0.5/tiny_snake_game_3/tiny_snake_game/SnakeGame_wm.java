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
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DELAY = 150;
    private static final int FOOD_COLOR = Color.RED.getRGB();
    private static final int SNAKE_COLOR = Color.GREEN.getRGB();
    private static final int EMPTY_COLOR = Color.BLACK.getRGB();

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private Random random = new Random();
    private Timer timer;
    private Direction direction = Direction.RIGHT;
    private boolean isHeadless = false;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.isHeadless = args.length > 0 && args[0].equals("headless");
        game.startGame();
    }

    public void startGame() {
        initializeGame();
        if (isHeadless) {
            runSelfTest();
        } else {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.addKeyListener(new TAdapter());
            frame.getContentPane().add(new BoardPanel());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            timer = new Timer(DELAY, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    updateGame();
                }
            });
            timer.start();
        }
    }

    private void initializeGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
        score = 0;
        gameOver = false;
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(direction);
            checkCollision();
            if (snake.get(0).equals(foodPosition)) {
                eatFood();
            }
        } else {
            timer.stop();
        }
    }

    public void renderGame() {
        // Rendering logic is handled by the BoardPanel class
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

    public void moveSnake(String directionStr) {
        Direction newDirection = Direction.valueOf(directionStr.toUpperCase());
        if ((newDirection == Direction.LEFT && direction == Direction.RIGHT) ||
            (newDirection == Direction.RIGHT && direction == Direction.LEFT) ||
            (newDirection == Direction.UP && direction == Direction.DOWN) ||
            (newDirection == Direction.DOWN && direction == Direction.UP)) {
            return;
        }
        direction = newDirection;

        Point head = snake.get(0);
        Point newHead = switch (direction) {
            case LEFT -> new Point(head.x - 1, head.y);
            case RIGHT -> new Point(head.x + 1, head.y);
            case UP -> new Point(head.x, head.y - 1);
            case DOWN -> new Point(head.x, head.y + 1);
        };

        snake.add(0, newHead);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodPosition));
        gameBoard[foodPosition.y][foodPosition.x] = FOOD_COLOR;
    }

    private void eatFood() {
        score++;
        snake.add(new Point(snake.get(snake.size() - 1)));
        placeFood();
    }

    public boolean selfTest() {
        initializeGame();
        moveSnake("RIGHT");
        moveSnake("DOWN");
        moveSnake("LEFT");
        moveSnake("UP");
        moveSnake("RIGHT");
        moveSnake("DOWN");

        // Check for basic movement
        if (!snake.get(0).equals(new Point(BOARD_WIDTH / 2 + 1, BOARD_HEIGHT / 2 + 1))) {
            return false;
        }

        // Place food at a known location
        foodPosition = new Point(BOARD_WIDTH / 2 + 2, BOARD_HEIGHT / 2 + 1);
        gameBoard[foodPosition.y][foodPosition.x] = FOOD_COLOR;

        // Move to eat the food
        moveSnake("RIGHT");

        // Check if food was eaten and score incremented
        if (score != 1 || !snake.get(0).equals(foodPosition)) {
            return false;
        }

        // Check for collision with wall
        for (int i = 0; i < BOARD_WIDTH; i++) {
            moveSnake("RIGHT");
        }
        if (!gameOver) {
            return false;
        }

        return true;
    }

    private enum Direction {
        LEFT, RIGHT, UP, DOWN
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != Direction.RIGHT)) {
                direction = Direction.LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != Direction.LEFT)) {
                direction = Direction.RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (direction != Direction.DOWN)) {
                direction = Direction.UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != Direction.UP)) {
                direction = Direction.DOWN;
            }
        }
    }

    private class BoardPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            doDrawing(g);
        }

        private void doDrawing(Graphics g) {
            for (Point point : snake) {
                drawSquare(g, point.x, point.y, SNAKE_COLOR);
            }
            drawSquare(g, foodPosition.x, foodPosition.y, FOOD_COLOR);
        }

        private void drawSquare(Graphics g, int col, int row, int color) {
            g.setColor(new Color(color));
            g.fillRect(col * 10, row * 10, 10, 10);
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension(BOARD_WIDTH * 10, BOARD_HEIGHT * 10);
        }
    }
}