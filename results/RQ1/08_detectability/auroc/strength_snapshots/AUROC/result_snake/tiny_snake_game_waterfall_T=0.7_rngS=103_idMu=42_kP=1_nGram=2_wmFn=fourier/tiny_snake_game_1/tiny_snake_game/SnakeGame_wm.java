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
    private Timer timer;
    private List<Point> snake;
    private Point food;
    private char direction;
    private boolean running;

    public SnakeGame() {
        initGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.startGame();
    }

    public void startGame() {
        snake = new ArrayList<>();
        snake.add(new Point(WIDTH / 2 / UNIT_SIZE, HEIGHT / 2 / UNIT_SIZE));
        placeFood();
        direction = 'R';
        running = true;
        gameOver = false;
        score = 0;
        timer = new Timer(DELAY, this);
        timer.start();
        setFocusable(true);
        addKeyListener(new TAdapter());
    }

    public void updateGame() {
        if (running) {
            moveSnake(direction);
            checkCollision();
            if (snake.get(0).equals(food)) {
                score++;
                placeFood();
            }
        }
    }

    public void renderGame() {
        if (running) {
            Graphics g = this.getGraphics();
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, WIDTH, HEIGHT);

            g.setColor(Color.RED);
            g.fillOval(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * UNIT_SIZE, point.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString(String.valueOf(score), (WIDTH - metrics.stringWidth(String.valueOf(score))) / 2, g.getFont().getSize());

            g.dispose();
        } else {
            gameOver();
        }
    }

    public void checkCollision() {
        // Check if head collides with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                running = false;
            }
        }

        // Check if head touches left border
        if (snake.get(0).x < 0) {
            running = false;
        }

        // Check if head touches right border
        if (snake.get(0).x >= WIDTH / UNIT_SIZE) {
            running = false;
        }

        // Check if head touches top border
        if (snake.get(0).y < 0) {
            running = false;
        }

        // Check if head touches bottom border
        if (snake.get(0).y >= HEIGHT / UNIT_SIZE) {
            running = false;
        }

        if (!running) {
            timer.stop();
        }
    }

    public void moveSnake(char direction) {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case 'U':
                head.y--;
                break;
            case 'D':
                head.y++;
                break;
            case 'L':
                head.x--;
                break;
            case 'R':
                head.x++;
                break;
        }
        snake.add(0, head);
        if (!head.equals(food)) {
            snake.remove(snake.size() - 1);
        }
    }

    public void placeFood() {
        Random random = new Random();
        food = new Point(random.nextInt(WIDTH / UNIT_SIZE), random.nextInt(HEIGHT / UNIT_SIZE));
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game can start and run a few iterations
        startGame();
        for (int i = 0; i < 10 && running; i++) {
            updateGame();
        }
        return !gameOver;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
        }
        repaint();
    }

    private void gameOver() {
        Graphics g = getGraphics();
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);
    }

    private class TAdapter extends KeyAdapter {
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

    private void initGame() {
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(Color.BLACK);
    }
}