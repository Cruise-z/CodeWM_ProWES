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
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            game.startGame();
        });
    }

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);
        setDoubleBuffered(true);
        random = new Random();
        initSnake();
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initSnake() {
        snake.clear();
        score = 0;
        gameOver = false;
        leftDirection = false;
        rightDirection = true;
        upDirection = false;
        downDirection = false;
        for (int z = 0; z < 3; z++) {
            snake.add(new Point(50 - z * 10, 50));
        }
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        if (!gameOver) {
            checkCollision();
            moveSnake();
        }
    }

    public void renderGame() {
        Graphics g = getGraphics();
        draw(g);
        Toolkit.getDefaultToolkit().sync();
        g.dispose();
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.red);
            g.fillOval(food.x, food.y, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.green);
                g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
            }

            g.setColor(Color.white);
            g.setFont(new Font("Helvetica", Font.BOLD, 14));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * DOT_SIZE - metrics.stringWidth("Score: " + score)) / 2, DOT_SIZE);
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    public void checkCollision() {
        for (int z = snake.size() - 1; z > 0; z--) {
            if ((z > 4) && (snake.get(z).equals(snake.get(0)))) {
                gameOver = true;
            }
        }

        if (snake.get(0).y >= BOARD_HEIGHT * DOT_SIZE) {
            gameOver = true;
        }

        if (snake.get(0).y < 0) {
            gameOver = true;
        }

        if (snake.get(0).x >= BOARD_WIDTH * DOT_SIZE) {
            gameOver = true;
        }

        if (snake.get(0).x < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake() {
        Point head = new Point(snake.get(0));
        if (leftDirection) {
            head.x -= DOT_SIZE;
        }
        if (rightDirection) {
            head.x += DOT_SIZE;
        }
        if (upDirection) {
            head.y -= DOT_SIZE;
        }
        if (downDirection) {
            head.y += DOT_SIZE;
        }

        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }

        snake.add(0, head);
    }

    public void placeFood() {
        int r = random.nextInt(RAND_POS);
        food = new Point((r * DOT_SIZE), (r * DOT_SIZE));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            renderGame();
        }
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!rightDirection)) {
                leftDirection = true;
                upDirection = false;
                downDirection = false;
            }

            if ((key == KeyEvent.VK_RIGHT) && (!leftDirection)) {
                rightDirection = true;
                upDirection = false;
                downDirection = false;
            }

            if ((key == KeyEvent.VK_UP) && (!downDirection)) {
                upDirection = true;
                rightDirection = false;
                leftDirection = false;
            }

            if ((key == KeyEvent.VK_DOWN) && (!upDirection)) {
                downDirection = true;
                rightDirection = false;
                leftDirection = false;
            }
        }
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initSnake();
        placeFood();
        moveSnake();
        return !gameOver && snake.size() == 4;
    }
}