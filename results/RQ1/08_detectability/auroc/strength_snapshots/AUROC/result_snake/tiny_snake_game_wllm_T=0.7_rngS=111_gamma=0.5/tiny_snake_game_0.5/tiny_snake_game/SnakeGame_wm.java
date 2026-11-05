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

    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private int score;
    private boolean gameOver;
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private char direction = 'R';
    private Timer timer;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.startGame();
    }

    public void startGame() {
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
        addKeyListener(new MyKeyAdapter());
        setFocusable(true);
        setBackground(Color.black);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void updateGame() {
        moveSnake(direction);
        checkCollision();
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.red);
            g.fillOval(food.x, food.y, UNIT_SIZE, UNIT_SIZE);

            for (Point bodyPart : snake) {
                g.setColor(new Color(45, 180, 0));
                g.fillRect(bodyPart.x, bodyPart.y, UNIT_SIZE, UNIT_SIZE);
            }

            g.setColor(Color.red);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    public void checkCollision() {
        // Head collides with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
            }
        }

        // Head touches left border
        if (snake.get(0).x < 0) {
            gameOver = true;
        }

        // Head touches right border
        if (snake.get(0).x >= WIDTH) {
            gameOver = true;
        }

        // Head touches top border
        if (snake.get(0).y < 0) {
            gameOver = true;
        }

        // Head touches bottom border
        if (snake.get(0).y >= HEIGHT) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(char direction) {
        Point head = snake.get(0);
        Point newHead = switch (direction) {
            case 'U' -> new Point(head.x, head.y - UNIT_SIZE);
            case 'D' -> new Point(head.x, head.y + UNIT_SIZE);
            case 'L' -> new Point(head.x - UNIT_SIZE, head.y);
            case 'R' -> new Point(head.x + UNIT_SIZE, head.y);
            default -> throw new IllegalArgumentException("Invalid direction");
        };

        snake.add(0, newHead);

        if (newHead.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void placeFood() {
        Random random = new Random();
        int x = random.nextInt((int) (WIDTH / UNIT_SIZE)) * UNIT_SIZE;
        int y = random.nextInt((int) (HEIGHT / UNIT_SIZE)) * UNIT_SIZE;
        food = new Point(x, y);
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH - metrics1.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        g.drawString("Game Over", (WIDTH - metrics1.stringWidth("Game Over")) / 2, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        renderGame();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if (direction != 'R') {
                        direction = 'L';
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (direction != 'L') {
                        direction = 'R';
                    }
                    break;
                case KeyEvent.VK_UP:
                    if (direction != 'D') {
                        direction = 'U';
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (direction != 'U') {
                        direction = 'D';
                    }
                    break;
            }
        }
    }

    public boolean selfTest() {
        // Simple self-test: check initial state
        return snake.size() == 1 && score == 0 && !gameOver && food != null;
    }
}