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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
            frame.setVisible(true);
            frame.setResizable(false);
            game.startGame();
        });
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
        gameOver = false;
        score = 0;
        direction = Direction.RIGHT;

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:
                        if (direction != Direction.DOWN) direction = Direction.UP;
                        break;
                    case KeyEvent.VK_DOWN:
                        if (direction != Direction.UP) direction = Direction.DOWN;
                        break;
                    case KeyEvent.VK_LEFT:
                        if (direction != Direction.RIGHT) direction = Direction.LEFT;
                        break;
                    case KeyEvent.VK_RIGHT:
                        if (direction != Direction.LEFT) direction = Direction.RIGHT;
                        break;
                }
            }
        });

        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                if (!gameOver) {
                    renderGame();
                } else {
                    timer.stop();
                }
            }
        });
        timer.start();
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

        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT || checkSelfCollision(head)) {
            gameOver = true;
            return;
        }

        snake.add(0, head);

        if (head.equals(foodPosition)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // Collision detection is handled in updateGame method
    }

    public void moveSnake(String direction) {
        // Movement is handled via key events
    }

    public void placeFood() {
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodPosition));
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game can be initialized and started
        startGame();
        return !gameOver && score == 0 && snake.size() == 1;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBoard(g);
        drawSnake(g);
        drawFood(g);
        if (gameOver) {
            drawGameOverMessage(g);
        }
    }

    private void drawBoard(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.GREEN);
        for (Point p : snake) {
            g.fillRect(p.x * 20, p.y * 20, 20, 20);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(foodPosition.x * 20, foodPosition.y * 20, 20, 20);
    }

    private void drawGameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (getWidth() - metr.stringWidth(msg)) / 2, getHeight() / 2);
    }

    private boolean checkSelfCollision(Point head) {
        for (Point bodyPart : snake.subList(1, snake.size())) {
            if (bodyPart.equals(head)) {
                return true;
            }
        }
        return false;
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}