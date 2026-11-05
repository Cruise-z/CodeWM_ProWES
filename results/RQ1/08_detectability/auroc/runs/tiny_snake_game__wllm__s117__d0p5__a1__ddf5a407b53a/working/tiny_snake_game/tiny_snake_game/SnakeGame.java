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

public class SnakeGame extends JPanel implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private boolean inGame;
    private Timer timer;
    private int snakeXDirection = 0;
    private int snakeYDirection = 0;

    public SnakeGame() {
        initGame();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);

        snake.clear();
        snake.add(new Point(50, 50));
        snake.add(new Point(40, 50));
        snake.add(new Point(30, 50));

        placeFood();

        inGame = true;
        score = 0;
        gameOver = false;

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (inGame) {
            g.setColor(Color.red);
            g.fillRect(food.x, food.y, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.green);
                g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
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

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    private void checkCollision() {
        for (int z = snake.size() - 1; z > 0; z--) {
            if ((z > 4) && (snake.get(0).x == snake.get(z).x) && (snake.get(0).y == snake.get(z).y)) {
                inGame = false;
            }
        }

        if (snake.get(0).y >= BOARD_HEIGHT * DOT_SIZE) {
            inGame = false;
        }

        if (snake.get(0).y < 0) {
            inGame = false;
        }

        if (snake.get(0).x >= BOARD_WIDTH * DOT_SIZE) {
            inGame = false;
        }

        if (snake.get(0).x < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                snakeYDirection = -DOT_SIZE;
                snakeXDirection = 0;
                break;
            case "DOWN":
                snakeYDirection = DOT_SIZE;
                snakeXDirection = 0;
                break;
            case "LEFT":
                snakeYDirection = 0;
                snakeXDirection = -DOT_SIZE;
                break;
            case "RIGHT":
                snakeYDirection = 0;
                snakeXDirection = DOT_SIZE;
                break;
        }
    }

    private void updateGame() {
        if (inGame) {
            checkCollision();
            checkFoodCollision();
            moveSnake();
        }

        repaint();
    }

    private void checkFoodCollision() {
        if (snake.get(0).equals(food)) {
            score += 10;
            placeFood();
            growSnake();
        }
    }

    private void growSnake() {
        Point tail = new Point(snake.get(snake.size() - 1));
        snake.add(tail);
    }

    private void placeFood() {
        Random random = new Random();
        int randX = (random.nextInt(RAND_POS) + 1) * DOT_SIZE;
        int randY = (random.nextInt(RAND_POS) + 1) * DOT_SIZE;
        food = new Point(randX, randY);
    }

    private void moveSnake() {
        for (int z = snake.size() - 1; z > 0; z--) {
            snake.get(z).setLocation(snake.get(z - 1));
        }

        Point head = snake.get(0);
        head.translate(snakeXDirection, snakeYDirection);
        snake.set(0, head);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            updateGame();
        }

        repaint();
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!snakeXDirection == DOT_SIZE)) {
                moveSnake("LEFT");
            }

            if ((key == KeyEvent.VK_RIGHT) && (!snakeXDirection == -DOT_SIZE)) {
                moveSnake("RIGHT");
            }

            if ((key == KeyEvent.VK_UP) && (!snakeYDirection == DOT_SIZE)) {
                moveSnake("UP");
            }

            if ((key == KeyEvent.VK_DOWN) && (!snakeYDirection == -DOT_SIZE)) {
                moveSnake("DOWN");
            }
        }
    }

    public boolean selfTest() {
        // Simple self-test: Check if the initial state is correct
        return snake.size() == 3 && score == 0 && !gameOver && !timer.isRunning();
    }
}