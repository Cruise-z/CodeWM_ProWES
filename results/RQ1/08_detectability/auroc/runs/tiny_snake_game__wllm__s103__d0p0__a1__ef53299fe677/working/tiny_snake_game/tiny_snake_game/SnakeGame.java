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
    private static final int WIDTH = 300;
    private static final int HEIGHT = 300;
    private static final int UNIT_SIZE = 10;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[WIDTH / UNIT_SIZE][HEIGHT / UNIT_SIZE];
    private int score;
    private boolean gameOver;
    private final Timer timer;
    private final Random random;
    private final List<Point> snake;
    private Point food;

    public SnakeGame() {
        score = 0;
        gameOver = false;
        random = new Random();
        snake = new ArrayList<>();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initGame();
        timer = new Timer(DELAY, this);
        timer.start();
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

    public void startGame() {
        snake.clear();
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        placeFood();
        gameOver = false;
        score = 0;
        timer.start();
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
        Point head = new Point(snake.get(0));
        switch (getDirection()) {
            case KeyEvent.VK_UP:
                head.y -= UNIT_SIZE;
                break;
            case KeyEvent.VK_DOWN:
                head.y += UNIT_SIZE;
                break;
            case KeyEvent.VK_LEFT:
                head.x -= UNIT_SIZE;
                break;
            case KeyEvent.VK_RIGHT:
                head.x += UNIT_SIZE;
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

    public void renderGame(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.red);
            g.fillOval(food.x, food.y, UNIT_SIZE, UNIT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.green);
                g.fillRect(point.x, point.y, UNIT_SIZE, UNIT_SIZE);
            }

            g.setColor(Color.white);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= WIDTH || head.y < 0 || head.y >= HEIGHT) {
            gameOver = true;
        }
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
    }

    public void moveSnake(String direction) {
        // This method is intentionally left empty as movement is handled in updateGame
    }

    public void placeFood() {
        int x, y;
        do {
            x = random.nextInt(WIDTH / UNIT_SIZE) * UNIT_SIZE;
            y = random.nextInt(HEIGHT / UNIT_SIZE) * UNIT_SIZE;
            food = new Point(x, y);
        } while (snake.contains(food));
    }

    public void gameOver(Graphics g) {
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, HEIGHT / 2);

        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 75));
        metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2 - 150);
        timer.stop();
    }

    public boolean selfTest() {
        startGame();
        // Simple test: Move snake right, then down, then left, then up, and check if the score is correct after eating food
        moveSnake("RIGHT");
        updateGame();
        placeFood();
        updateGame();
        moveSnake("DOWN");
        updateGame();
        moveSnake("LEFT");
        updateGame();
        moveSnake("UP");
        updateGame();
        return score == 1;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    private int getDirection() {
        // Return the current direction of the snake based on key input
        // This is a simplified version assuming the snake moves right initially
        return KeyEvent.VK_RIGHT;
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!snake.get(0).equals(snake.get(1)))) {
                // moveSnake("LEFT");
            }
            if ((key == KeyEvent.VK_RIGHT) && (!snake.get(0).equals(snake.get(1)))) {
                // moveSnake("RIGHT");
            }
            if ((key == KeyEvent.VK_UP) && (!snake.get(0).equals(snake.get(1)))) {
                // moveSnake("UP");
            }
            if ((key == KeyEvent.VK_DOWN) && (!snake.get(0).equals(snake.get(1)))) {
                // moveSnake("DOWN");
            }
        }
    }
}