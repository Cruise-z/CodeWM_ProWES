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
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[WIDTH / DOT_SIZE][HEIGHT / DOT_SIZE];
    private int score;
    private boolean gameOver;
    private Timer timer;
    private final List<Point> snake;
    private Point food;
    private char direction;
    private boolean leftDirection;
    private boolean rightDirection;
    private boolean upDirection;
    private boolean downDirection;
    private Random random;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        snake = new ArrayList<>();
        random = new Random();
        setFocusable(true);
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        addKeyListener(new TAdapter());
        initSnake();
        placeFood();
        gameOver = false;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initSnake() {
        snake.clear();
        score = 0;
        direction = 'R';
        leftDirection = false;
        rightDirection = true;
        upDirection = false;
        downDirection = false;

        snake.add(new Point(50, 50));
        snake.add(new Point(40, 50));
        snake.add(new Point(30, 50));
    }

    private void placeFood() {
        int r = random.nextInt(RAND_POS);
        food = new Point((r * DOT_SIZE), (random.nextInt(RAND_POS) * DOT_SIZE));
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillOval(food.x, food.y, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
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
        g.drawString(msg, (WIDTH - metr.stringWidth(msg)) / 2, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            checkCollision();
            moveSnake();
            repaint();
        }
    }

    private void checkCollision() {
        // Check if snake hits itself
        for (int i = snake.size() - 1; i > 0; i--) {
            if ((i > 4) && (snake.get(0).x == snake.get(i).x) && (snake.get(0).y == snake.get(i).y)) {
                gameOver = true;
            }
        }

        // Check if snake hits the wall
        if (snake.get(0).y >= HEIGHT) {
            gameOver = true;
        }
        if (snake.get(0).y < 0) {
            gameOver = true;
        }
        if (snake.get(0).x >= WIDTH) {
            gameOver = true;
        }
        if (snake.get(0).x < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake() {
        Point head = snake.get(0);
        Point newHead = switch (direction) {
            case 'U' -> new Point(head.x, head.y - DOT_SIZE);
            case 'D' -> new Point(head.x, head.y + DOT_SIZE);
            case 'L' -> new Point(head.x - DOT_SIZE, head.y);
            case 'R' -> new Point(head.x + DOT_SIZE, head.y);
            default -> throw new IllegalStateException("Unexpected value: " + direction);
        };

        snake.add(0, newHead);

        if (newHead.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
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
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (!leftDirection)) {
                rightDirection = true;
                upDirection = false;
                downDirection = false;
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (!downDirection)) {
                upDirection = true;
                rightDirection = false;
                leftDirection = false;
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (!upDirection)) {
                downDirection = true;
                rightDirection = false;
                leftDirection = false;
                direction = 'D';
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        game.startGame();
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        moveSnake();
        checkCollision();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        checkCollision();
    }

    public void moveSnake(String direction) {
        this.direction = direction.charAt(0);
        updateGame();
    }

    public void placeFood() {
        placeFood();
    }

    public boolean selfTest() {
        initSnake();
        placeFood();
        moveSnake("R");
        moveSnake("R");
        moveSnake("R");
        moveSnake("R");
        return !gameOver && snake.size() == 4;
    }
}