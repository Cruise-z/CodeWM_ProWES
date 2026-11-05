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
    private static final int DELAY = 140;
    private static final int FOOD_SIZE = 10;
    private static final int SNAKE_SIZE = 10;
    private static final int INITIAL_SNAKE_LENGTH = 3;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(game);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            game.startGame();
        });
    }

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * SNAKE_SIZE, BOARD_HEIGHT * SNAKE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        random = new Random();
        initGame();
    }

    private void initGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';

        // Initialize snake at the center of the board
        int x = BOARD_WIDTH / 2 * SNAKE_SIZE;
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(x - i * SNAKE_SIZE, BOARD_HEIGHT / 2 * SNAKE_SIZE));
        }

        placeFood();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!gameOver) {
            // Draw food
            g.setColor(Color.RED);
            g.fillRect(food.x, food.y, FOOD_SIZE, FOOD_SIZE);

            // Draw snake
            g.setColor(Color.GREEN);
            for (Point point : snake) {
                g.fillRect(point.x, point.y, SNAKE_SIZE, SNAKE_SIZE);
            }

            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * SNAKE_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * SNAKE_SIZE / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            checkCollision();
            moveSnake(direction);
            placeFood();
            updateGame();
        }
        repaint();
    }

    private void checkCollision() {
        // Check for head collision with body
        for (int i = snake.size() - 1; i > 0; i--) {
            if ((i > 4) && (snake.get(0).equals(snake.get(i)))) {
                gameOver = true;
            }
        }

        // Check for head collision with walls
        if (snake.get(0).x >= BOARD_WIDTH * SNAKE_SIZE) {
            gameOver = true;
        }
        if (snake.get(0).y >= BOARD_HEIGHT * SNAKE_SIZE) {
            gameOver = true;
        }
        if (snake.get(0).x < 0) {
            gameOver = true;
        }
        if (snake.get(0).y < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(char direction) {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case 'U':
                head.y -= SNAKE_SIZE;
                break;
            case 'D':
                head.y += SNAKE_SIZE;
                break;
            case 'L':
                head.x -= SNAKE_SIZE;
                break;
            case 'R':
                head.x += SNAKE_SIZE;
                break;
        }
        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    private void placeFood() {
        if (snake.stream().noneMatch(p -> p.equals(food))) {
            return;
        }
        int foodX = (random.nextInt(BOARD_WIDTH)) * SNAKE_SIZE;
        int foodY = (random.nextInt(BOARD_HEIGHT)) * SNAKE_SIZE;
        food = new Point(foodX, foodY);
    }

    private void updateGame() {
        // Check if snake has eaten the food
        if (snake.get(0).equals(food)) {
            score++;
            snake.add(new Point(snake.get(snake.size() - 1)));
        }
    }

    private void startGame() {
        initGame();
    }

    private boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initGame();
        direction = 'R';
        moveSnake(direction);
        checkCollision();
        return !gameOver;
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != 'R')) {
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != 'L')) {
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (direction != 'D')) {
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != 'U')) {
                direction = 'D';
            }
        }
    }
}