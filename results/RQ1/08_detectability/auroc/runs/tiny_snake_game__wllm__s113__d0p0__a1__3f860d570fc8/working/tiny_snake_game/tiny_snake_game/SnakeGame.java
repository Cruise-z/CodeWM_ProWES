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
    private static final int INITIAL_SNAKE_SIZE = 3;
    private static final int FOOD = 1;
    private static final int SNAKE = 2;

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private Point food;
    private Timer timer;
    private Direction direction;
    private Random random;

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            game.startGame();
        });
    }

    public SnakeGame() {
        gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        snake = new ArrayList<>();
        random = new Random();
        initSnake();
        placeFood();
        gameOver = false;
        score = 0;
        direction = Direction.RIGHT;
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
    }

    public void startGame() {
        timer.start();
    }

    private void updateGame() {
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

    private void renderGame() {
        repaint();
    }

    private void checkCollision() {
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

    private void moveSnake(String direction) {
        switch (direction) {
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

    private void placeFood() {
        food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        while (snake.contains(food)) {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        }
        gameBoard[food.y][food.x] = FOOD;
    }

    private void initSnake() {
        for (int i = 0; i < INITIAL_SNAKE_SIZE; i++) {
            snake.add(new Point(INITIAL_SNAKE_SIZE - i - 1, 0));
            gameBoard[0][INITIAL_SNAKE_SIZE - i - 1] = SNAKE;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(food.x * getTileSize(), food.y * getTileSize(), getTileSize(), getTileSize());

            g.setColor(Color.GREEN);
            for (Point point : snake) {
                g.fillRect(point.x * getTileSize(), point.y * getTileSize(), getTileSize(), getTileSize());
            }

            g.setColor(Color.WHITE);
            g.drawString("Score: " + score, 5, getTileSize());
        } else {
            g.setColor(Color.RED);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Game Over", (BOARD_WIDTH * getTileSize() - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * getTileSize() / 2);
        }
    }

    private int getTileSize() {
        return 20;
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(BOARD_WIDTH * getTileSize(), BOARD_HEIGHT * getTileSize());
    }

    private void addKeyListener() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:
                        moveSnake("UP");
                        break;
                    case KeyEvent.VK_DOWN:
                        moveSnake("DOWN");
                        break;
                    case KeyEvent.VK_LEFT:
                        moveSnake("LEFT");
                        break;
                    case KeyEvent.VK_RIGHT:
                        moveSnake("RIGHT");
                        break;
                }
            }
        });
        setFocusable(true);
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game can run
        initSnake();
        placeFood();
        moveSnake("RIGHT");
        moveSnake("UP");
        moveSnake("LEFT");
        moveSnake("DOWN");
        return !gameOver && score == 0;
    }

    public SnakeGame() {
        gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        snake = new ArrayList<>();
        random = new Random();
        initSnake();
        placeFood();
        gameOver = false;
        score = 0;
        direction = Direction.RIGHT;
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
        addKeyListener();
    }
}