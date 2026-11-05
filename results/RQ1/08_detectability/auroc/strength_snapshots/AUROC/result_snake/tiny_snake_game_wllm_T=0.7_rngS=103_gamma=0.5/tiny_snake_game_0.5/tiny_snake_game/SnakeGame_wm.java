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

        // Headless mode test
        if (args.length > 0 && args[0].equals("--headless")) {
            System.out.println("Running self-test in headless mode...");
            if (!game.selfTest()) {
                System.err.println("Self-test failed!");
            } else {
                System.out.println("Self-test passed!");
            }
            System.exit(0);
        }
    }

    private void initGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';
        running = true;

        // Initial snake position
        snake.add(new Point(WIDTH / 2 / UNIT_SIZE, HEIGHT / 2 / UNIT_SIZE));

        placeFood();
        timer.start();
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        if (running) {
            moveSnake();
            checkCollision();
        }
    }

    public void renderGame() {
        if (running) {
            Graphics g = this.getGraphics();
            draw(g);
            g.dispose();
        } else {
            gameOver(g);
        }
    }

    private void draw(Graphics g) {
        if (running) {
            g.setColor(Color.RED);
            g.fillOval(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * UNIT_SIZE, point.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }

            g.setColor(Color.RED);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        }
    }

    private void moveSnake() {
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

    public void checkCollision() {
        // Check head collision with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                running = false;
                break;
            }
        }

        // Check head collision with wall
        if (snake.get(0).x < 0 || snake.get(0).x >= WIDTH / UNIT_SIZE || snake.get(0).y < 0 || snake.get(0).y >= HEIGHT / UNIT_SIZE) {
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
        int x, y;
        do {
            x = random.nextInt(WIDTH / UNIT_SIZE);
            y = random.nextInt(HEIGHT / UNIT_SIZE);
            food = new Point(x, y);
        } while (snake.contains(food));
    }

    public boolean selfTest() {
        // Basic self-test for game mechanics
        initGame();

        // Test moving snake right and eating food
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");

        if (score != 1) {
            return false;
        }

        // Test collision with wall
        for (int i = 0; i < WIDTH / UNIT_SIZE; i++) {
            moveSnake("RIGHT");
        }

        if (running) {
            return false;
        }

        // Test collision with self
        initGame();
        moveSnake("DOWN");
        moveSnake("DOWN");
        moveSnake("LEFT");
        moveSnake("UP");

        if (running) {
            return false;
        }

        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            renderGame();
        }
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    moveSnake("LEFT");
                    break;
                case KeyEvent.VK_RIGHT:
                    moveSnake("RIGHT");
                    break;
                case KeyEvent.VK_UP:
                    moveSnake("UP");
                    break;
                case KeyEvent.VK_DOWN:
                    moveSnake("DOWN");
                    break;
            }
        }
    }
}