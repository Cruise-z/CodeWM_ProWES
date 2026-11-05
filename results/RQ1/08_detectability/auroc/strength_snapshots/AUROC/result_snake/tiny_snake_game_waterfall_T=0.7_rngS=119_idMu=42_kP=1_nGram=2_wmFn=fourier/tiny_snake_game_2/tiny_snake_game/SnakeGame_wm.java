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
    private static final int SCALE = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int DELAY = 150;

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private Point food;
    private Timer timer;
    private int directionX;
    private int directionY;
    private Random random;

    public SnakeGame() {
        this.setPreferredSize(new Dimension(BOARD_WIDTH * SCALE, BOARD_HEIGHT * SCALE));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(new TAdapter());
        this.initGame();
    }

    private void initGame() {
        this.gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        this.score = 0;
        this.gameOver = false;
        this.snake = new ArrayList<>();
        this.random = new Random();

        // Initialize snake position
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(BOARD_WIDTH / 2 - i, BOARD_HEIGHT / 2));
        }
        this.directionX = 1;
        this.directionY = 0;
        this.placeFood();
        this.timer = new Timer(DELAY, this);
        this.timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            checkCollision();
        }
        repaint();
    }

    public void updateGame() {
        Point head = new Point(snake.get(0).x + directionX, snake.get(0).y + directionY);
        snake.add(0, head);

        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(food.x * SCALE, food.y * SCALE, SCALE, SCALE);

            g.setColor(Color.GREEN);
            for (Point point : snake) {
                g.fillRect(point.x * SCALE, point.y * SCALE, SCALE, SCALE);
            }

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Score: " + score, 10, 20);
        } else {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("Game Over", (BOARD_WIDTH * SCALE) / 4, (BOARD_HEIGHT * SCALE) / 2);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Press R to Restart", (BOARD_WIDTH * SCALE) / 4, (BOARD_HEIGHT * SCALE) / 2 + 50);
        }
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check collision with walls
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        // Check collision with itself
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                break;
            }
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                if (directionY != 1) {
                    directionX = 0;
                    directionY = -1;
                }
                break;
            case "DOWN":
                if (directionY != -1) {
                    directionX = 0;
                    directionY = 1;
                }
                break;
            case "LEFT":
                if (directionX != 1) {
                    directionX = -1;
                    directionY = 0;
                }
                break;
            case "RIGHT":
                if (directionX != -1) {
                    directionX = 1;
                    directionY = 0;
                }
                break;
        }
    }

    public void placeFood() {
        food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        while (snake.contains(food)) {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        }
    }

    public boolean selfTest() {
        // Basic self-test: Check if initial conditions are correct
        if (score != 0 || gameOver || snake.size() != INITIAL_SNAKE_LENGTH || food == null) {
            return false;
        }
        // Add more tests as needed
        return true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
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

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            switch (key) {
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
                case KeyEvent.VK_R:
                    if (gameOver) {
                        initGame();
                    }
                    break;
            }
        }
    }
}