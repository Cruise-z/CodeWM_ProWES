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
    private static final int BOARD_HEIGHT = 20;
    private static final int FOOD_SYMBOL = 1;
    private static final int SNAKE_SYMBOL = 2;
    private static final int EMPTY_SYMBOL = 0;
    private static final int DELAY = 150;

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private Point food;
    private Timer timer;
    private Direction direction;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SnakeGame::new);
    }

    public SnakeGame() {
        initGame();
        startGame();
    }

    private void initGame() {
        gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        score = 0;
        gameOver = false;
        snake = new ArrayList<>();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        food = new Point();
        direction = Direction.RIGHT;
        addFood();

        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.addKeyListener(new TAdapter());
        frame.add(new BoardPanel());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void startGame() {
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                checkCollision();
            }
        });
        timer.start();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(direction);
        }
    }

    public void renderGame() {
        // Rendering handled by BoardPanel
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
        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case "UP":
                head.y--;
                break;
            case "DOWN":
                head.y++;
                break;
            case "LEFT":
                head.x--;
                break;
            case "RIGHT":
                head.x++;
                break;
        }
        snake.add(0, head);
        if (head.equals(food)) {
            score++;
            addFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void placeFood() {
        Random random = new Random();
        food.x = random.nextInt(BOARD_WIDTH);
        food.y = random.nextInt(BOARD_HEIGHT);
        while (isSnakeOnFood()) {
            food.x = random.nextInt(BOARD_WIDTH);
            food.y = random.nextInt(BOARD_HEIGHT);
        }
        gameBoard[food.y][food.x] = FOOD_SYMBOL;
    }

    private void addFood() {
        food = new Point();
        placeFood();
    }

    private boolean isSnakeOnFood() {
        for (Point bodyPart : snake) {
            if (bodyPart.equals(food)) {
                return true;
            }
        }
        return false;
    }

    public boolean selfTest() {
        // Basic self-test to ensure game components are initialized correctly
        if (gameBoard == null || gameBoard.length != BOARD_HEIGHT || gameBoard[0].length != BOARD_WIDTH) {
            return false;
        }
        if (snake.isEmpty()) {
            return false;
        }
        if (food == null) {
            return false;
        }
        if (timer == null) {
            return false;
        }
        return true;
    }

    private class BoardPanel extends JPanel {
        public BoardPanel() {
            setPreferredSize(new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20));
            setBackground(Color.BLACK);
            setFocusable(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            doDrawing(g);
        }

        private void doDrawing(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setColor(Color.GREEN);
            for (Point bodyPart : snake) {
                g2d.fillRect(bodyPart.x * 20, bodyPart.y * 20, 20, 20);
            }
            g2d.setColor(Color.RED);
            g2d.fillOval(food.x * 20, food.y * 20, 20, 20);
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 20));
            g2d.drawString("Score: " + score, 10, 20);
            if (gameOver) {
                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("Arial", Font.BOLD, 40));
                g2d.drawString("Game Over", (getWidth() - 150) / 2, getHeight() / 2);
            }
        }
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

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}