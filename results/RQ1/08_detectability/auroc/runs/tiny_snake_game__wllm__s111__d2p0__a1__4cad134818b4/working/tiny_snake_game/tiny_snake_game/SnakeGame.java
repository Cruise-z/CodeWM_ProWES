package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame implements KeyListener, ActionListener {
    private static final int WIDTH = 40;
    private static final int HEIGHT = 40;
    private static final int DOT_SIZE = 20;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[HEIGHT][WIDTH];
    private final List<Point> snakeParts = new ArrayList<>();
    private int apple_x;
    private int apple_y;

    private int score;
    private boolean inGame;
    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    private boolean headlessMode = false;

    private Timer timer;
    private final Random random = new Random();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            if (game.headlessMode) {
                game.selfTest();
            } else {
                JFrame frame = new JFrame("Snake Game");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.getContentPane().add(game);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
                game.initGame();
            }
        });
    }

    public SnakeGame() {
        initGame();
    }

    public void startGame() {
        inGame = true;
        score = 0;
        snakeParts.clear();
        snakeParts.add(new Point(WIDTH / 2, HEIGHT / 2));
        locateApple();
        timer.start();
    }

    public void initGame() {
        addKeyListener(this);
        setBackground(Color.black);
        setFocusable(true);
        setPreferredSize(new Dimension(WIDTH * DOT_SIZE, HEIGHT * DOT_SIZE));

        timer = new Timer(DELAY, this);
        startGame();
    }

    public void updateGame() {
        checkApple();
        checkCollision();
        moveSnake();
    }

    public void renderGame(Graphics g) {
        if (inGame) {
            g.setColor(Color.red);
            g.fillOval(apple_x, apple_y, DOT_SIZE, DOT_SIZE);

            for (Point point : snakeParts) {
                g.setColor(Color.green);
                g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
            }

            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOver(g);
        }
    }

    public void checkCollision() {
        // Check for head collision with body
        for (int i = snakeParts.size() - 1; i > 0; i--) {
            if (snakeParts.get(0).equals(snakeParts.get(i))) {
                inGame = false;
                break;
            }
        }

        // Check for head collision with wall
        if (snakeParts.get(0).x < 0 || snakeParts.get(0).x >= WIDTH ||
            snakeParts.get(0).y < 0 || snakeParts.get(0).y >= HEIGHT) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
        }
    }

    public void moveSnake() {
        Point head = new Point(snakeParts.get(0));
        if (leftDirection) {
            head.x--;
        }
        if (rightDirection) {
            head.x++;
        }
        if (upDirection) {
            head.y--;
        }
        if (downDirection) {
            head.y++;
        }
        snakeParts.add(0, head);
        snakeParts.remove(snakeParts.size() - 1);
    }

    public void checkApple() {
        if (snakeParts.get(0).x == apple_x && snakeParts.get(0).y == apple_y) {
            score += 10;
            locateApple();
            snakeParts.add(new Point(snakeParts.get(snakeParts.size() - 1)));
        }
    }

    public void locateApple() {
        apple_x = ((random.nextInt(RAND_POS) + 1) * DOT_SIZE);
        apple_y = ((random.nextInt(RAND_POS) + 1) * DOT_SIZE);
    }

    public void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, HEIGHT * DOT_SIZE / 2);
    }

    public void selfTest() {
        startGame();

        // Simple test to check if the snake can eat an apple and grow
        snakeParts.set(0, new Point(apple_x / DOT_SIZE, apple_y / DOT_SIZE));
        updateGame();
        assert snakeParts.size() == 2 : "Snake did not grow after eating an apple";

        // Simple test to check if the game ends when the snake collides with the wall
        snakeParts.set(0, new Point(-1, 0));
        updateGame();
        assert !inGame : "Game did not end after snake colliding with the wall";

        // Simple test to check if the game ends when the snake collides with itself
        snakeParts.clear();
        snakeParts.add(new Point(5, 5));
        snakeParts.add(new Point(5, 4));
        snakeParts.add(new Point(5, 3));
        snakeParts.set(0, new Point(5, 4));
        updateGame();
        assert !inGame : "Game did not end after snake colliding with itself";

        System.out.println("All tests passed!");
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            updateGame();
        }
        repaint();
    }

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

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}