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
    private char direction;
    private Timer timer;
    private boolean inGame;
    private boolean headlessMode;

    public SnakeGame(boolean headlessMode) {
        this.headlessMode = headlessMode;
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);

        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        direction = 'R';
        inGame = true;
        gameOver = false;
        score = 0;
        placeFood();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (inGame) {
            drawFood(g);
            drawSnake(g);
            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOver(g);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.red);
        g.fillRect(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.green);
        for (Point point : snake) {
            g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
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
        // Check for collision with body
        for (int z = snake.size() - 1; z > 0; z--) {
            if ((z > 4) && (snake.get(0).equals(snake.get(z)))) {
                inGame = false;
            }
        }

        // Check for collision with border
        if (snake.get(0).y >= BOARD_HEIGHT || snake.get(0).y < 0 ||
            snake.get(0).x >= BOARD_WIDTH || snake.get(0).x < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
            gameOver = true;
        }
    }

    private void moveSnake(String direction) {
        Point head = snake.get(0);
        Point newHead = switch (direction) {
            case "U" -> new Point(head.x, head.y - 1);
            case "D" -> new Point(head.x, head.y + 1);
            case "L" -> new Point(head.x - 1, head.y);
            case "R" -> new Point(head.x + 1, head.y);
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

    private void placeFood() {
        Random rand = new Random();
        int x = rand.nextInt(RAND_POS);
        int y = rand.nextInt(RAND_POS);
        food = new Point(x, y);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            checkCollision();
            moveSnake(String.valueOf(direction));
        }

        if (!headlessMode) {
            repaint();
        }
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

    public static void main(String[] args) {
        boolean headlessMode = false;
        if (args.length > 0 && args[0].equals("--headless")) {
            headlessMode = true;
        }

        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame(headlessMode);
        frame.add(game);
        frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(!headlessMode);

        if (headlessMode) {
            game.selfTest();
        }
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        checkCollision();
        moveSnake(String.valueOf(direction));
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        checkCollision();
    }

    public void moveSnake(String direction) {
        moveSnake(direction);
    }

    public void placeFood() {
        placeFood();
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        startGame();
        moveSnake("R");
        moveSnake("R");
        moveSnake("R");
        moveSnake("U");
        moveSnake("U");
        moveSnake("L");
        moveSnake("L");
        moveSnake("D");
        moveSnake("D");

        return !gameOver;
    }
}