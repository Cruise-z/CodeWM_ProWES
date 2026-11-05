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
    private char direction;
    private boolean running;

    public SnakeGame() {
        this.random = new Random();
        this.snake = new ArrayList<>();
        this.timer = new Timer(DELAY, this);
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
        snake.clear();
        snake.add(new Point(WIDTH / UNIT_SIZE / 2, HEIGHT / UNIT_SIZE / 2));
        placeFood();
        score = 0;
        direction = 'R';
        running = true;
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            checkCollision();
        }
        repaint();
    }

    public void updateGame() {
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

        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame(Graphics g) {
        if (running) {
            g.setColor(Color.RED);
            g.fillOval(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * UNIT_SIZE, point.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }

            g.setColor(Color.BLUE);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check if head collides with body
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                running = false;
                break;
            }
        }

        // Check if head collides with left border
        if (head.x < 0) {
            running = false;
        }

        // Check if head collides with right border
        if (head.x >= WIDTH / UNIT_SIZE) {
            running = false;
        }

        // Check if head collides with top border
        if (head.y < 0) {
            running = false;
        }

        // Check if head collides with bottom border
        if (head.y >= HEIGHT / UNIT_SIZE) {
            running = false;
        }

        if (!running) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                if (this.direction != 'D') {
                    this.direction = 'U';
                }
                break;
            case "DOWN":
                if (this.direction != 'U') {
                    this.direction = 'D';
                }
                break;
            case "LEFT":
                if (this.direction != 'R') {
                    this.direction = 'L';
                }
                break;
            case "RIGHT":
                if (this.direction != 'L') {
                    this.direction = 'R';
                }
                break;
        }
    }

    public void placeFood() {
        int x = random.nextInt(WIDTH / UNIT_SIZE);
        int y = random.nextInt(HEIGHT / UNIT_SIZE);
        food = new Point(x, y);
    }

    public void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);

        g.setColor(Color.BLUE);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, HEIGHT / 2 + g.getFont().getSize());
    }

    public boolean selfTest() {
        startGame();
        moveSnake("RIGHT");
        updateGame();
        if (snake.get(0).x != 1 || snake.size() != 1) {
            return false;
        }
        moveSnake("DOWN");
        updateGame();
        if (snake.get(0).y != 1 || snake.size() != 1) {
            return false;
        }
        food = new Point(1, 1);
        updateGame();
        if (score != 1 || snake.size() != 2) {
            return false;
        }
        return true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:
                        moveSnake("UP");
                        break;
                    case KeyEvent.VK_DOWN:
                        moveSnake("DOWN");
                        break;
                    case KeyEvent.VK_LEFT:
                        moveSnake("LEFT");
                        break;
                    case KeyEvent.VK_RIGHT:
                        moveSnake("RIGHT");
                        break;
                }
            }
        });
    }
}