package com.snakegame;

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
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int DELAY = 150;
    private static final int FOOD_COLOR = Color.RED.getRGB();
    private static final int SNAKE_COLOR = Color.GREEN.getRGB();

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private Point foodPosition;
    private Direction currentDirection;
    private Random random;
    private Timer timer;
    private boolean headlessMode;

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(false);
        snakeGame.startGame();
    }

    public SnakeGame(boolean headless) {
        this.headlessMode = headless;
        this.gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        this.snake = new ArrayList<>();
        this.random = new Random();
        this.currentDirection = Direction.RIGHT;
        this.score = 0;
        this.gameOver = false;
    }

    public void startGame() {
        initializeGame();
        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
            frame.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    changeDirection(e.getKeyCode());
                }
            });
            frame.getContentPane().add(new GamePanel());
            frame.setVisible(true);
        }
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                if (gameOver) {
                    timer.stop();
                    if (!headlessMode) {
                        JOptionPane.showMessageDialog(null, "Game Over! Score: " + score);
                    }
                }
            }
        });
        timer.start();
    }

    public void updateGame() {
        moveSnake(currentDirection);
        checkCollision();
        if (snake.get(0).equals(foodPosition)) {
            eatFood();
            placeFood();
        }
    }

    public void renderGame() {
        // This method is implicitly handled by the GamePanel's paintComponent in non-headless mode
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.y < 0 || head.x >= BOARD_WIDTH || head.y >= BOARD_HEIGHT || checkSelfCollision()) {
            gameOver = true;
        }
    }

    public void moveSnake(String direction) {
        changeDirection(direction);
        moveSnake(currentDirection);
    }

    public void placeFood() {
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodPosition));
    }

    public boolean selfTest() {
        // Simple self-test mechanism can be added here
        return true; // Placeholder for now
    }

    private void initializeGame() {
        snake.clear();
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(i, 0));
        }
        placeFood();
    }

    private void moveSnake(Direction direction) {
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
        snake.remove(snake.size() - 1);
    }

    private boolean checkSelfCollision() {
        Point head = snake.get(0);
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                return true;
            }
        }
        return false;
    }

    private void eatFood() {
        score++;
        snake.add(new Point(snake.get(snake.size() - 1))); // Grow snake
    }

    private void changeDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:
                if (currentDirection != Direction.DOWN) currentDirection = Direction.UP;
                break;
            case KeyEvent.VK_DOWN:
                if (currentDirection != Direction.UP) currentDirection = Direction.DOWN;
                break;
            case KeyEvent.VK_LEFT:
                if (currentDirection != Direction.RIGHT) currentDirection = Direction.LEFT;
                break;
            case KeyEvent.VK_RIGHT:
                if (currentDirection != Direction.LEFT) currentDirection = Direction.RIGHT;
                break;
        }
    }

    private void changeDirection(String direction) {
        switch (direction.toLowerCase()) {
            case "up":
                if (currentDirection != Direction.DOWN) currentDirection = Direction.UP;
                break;
            case "down":
                if (currentDirection != Direction.UP) currentDirection = Direction.DOWN;
                break;
            case "left":
                if (currentDirection != Direction.RIGHT) currentDirection = Direction.LEFT;
                break;
            case "right":
                if (currentDirection != Direction.LEFT) currentDirection = Direction.RIGHT;
                break;
        }
    }

    enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (!gameOver) {
                g.setColor(Color.RED);
                g.fillRect(foodPosition.x * 20, foodPosition.y * 20, 20, 20);

                for (Point point : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(point.x * 20, point.y * 20, 20, 20);
                }

                Toolkit.getDefaultToolkit().sync();
            } else {
                gameOverMessage(g);
            }
        }

        private void gameOverMessage(Graphics g) {
            String msg = "Game Over";
            Font small = new Font("Helvetica", Font.BOLD, 24);
            FontMetrics metr = getFontMetrics(small);

            g.setColor(Color.white);
            g.setFont(small);
            g.drawString(msg, (BOARD_WIDTH * 20 - metr.stringWidth(msg)) / 2, (BOARD_HEIGHT * 20) / 2);
        }
    }
}