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
    private static final int DELAY = 150;
    private static final int FOOD_INITIAL_X = 15;
    private static final int FOOD_INITIAL_Y = 15;

    private int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score = 0;
    private boolean gameOver = false;
    private Timer timer;
    private List<Point> snake;
    private Point food;
    private char direction = 'R'; // R (Right), L (Left), U (Up), D (Down)
    private boolean inHeadlessMode = false;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            game.startGame();
        });
    }

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        snake = new ArrayList<>();
        snake.add(new Point(10, 10));
        snake.add(new Point(9, 10));
        snake.add(new Point(8, 10));

        food = new Point(FOOD_INITIAL_X, FOOD_INITIAL_Y);

        timer = new Timer(DELAY, this);
        timer.start();

        setFocusable(true);
        addKeyListener(new TAdapter());
    }

    public void startGame() {
        if (!inHeadlessMode) {
            timer.start();
        }
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(direction);
            checkCollision();
        }
    }

    public void renderGame() {
        if (!inHeadlessMode) {
            repaint();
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
            g.fillRect(food.x * 20, food.y * 20, 20, 20);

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
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * 20 - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * 20 / 2);
    }

    public void checkCollision() {
        // Check if snake hits itself
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
            }
        }

        // Check if snake hits the wall
        if (snake.get(0).x >= BOARD_WIDTH || snake.get(0).x < 0 ||
            snake.get(0).y >= BOARD_HEIGHT || snake.get(0).y < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(char direction) {
        Point head = new Point(snake.get(0));

        switch (direction) {
            case 'R':
                head.x++;
                break;
            case 'L':
                head.x--;
                break;
            case 'U':
                head.y--;
                break;
            case 'D':
                head.y++;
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

    public void placeFood() {
        Random random = new Random();
        food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));

        // Ensure food does not spawn inside the snake
        while (snake.contains(food)) {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        }
    }

    public boolean selfTest() {
        // Simple self-test: check initial state
        if (snake.size() != 3) return false;
        if (food.x != FOOD_INITIAL_X || food.y != FOOD_INITIAL_Y) return false;
        if (score != 0) return false;
        if (gameOver) return false;
        if (direction != 'R') return false;

        // Test moving right
        moveSnake('R');
        if (snake.get(0).x != 11 || snake.get(0).y != 10) return false;

        // Test collision detection
        snake.clear();
        snake.add(new Point(10, 10));
        snake.add(new Point(9, 10));
        snake.add(new Point(8, 10));
        snake.add(new Point(7, 10));
        snake.add(new Point(6, 10));
        snake.add(new Point(5, 10));
        snake.add(new Point(4, 10));
        snake.add(new Point(3, 10));
        snake.add(new Point(2, 10));
        snake.add(new Point(1, 10));
        snake.add(new Point(0, 10));
        snake.add(new Point(-1, 10)); // Out of bounds
        checkCollision();
        if (!gameOver) return false;

        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }

        renderGame();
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