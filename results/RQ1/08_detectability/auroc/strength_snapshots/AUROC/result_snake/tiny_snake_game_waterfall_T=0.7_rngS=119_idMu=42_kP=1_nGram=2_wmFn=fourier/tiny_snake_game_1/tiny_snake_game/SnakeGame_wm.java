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
    private static final int DELAY = 150;
    private static final int FOOD = 1;
    private static final int SNAKE = 2;

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private Timer timer;
    private List<Point> snake;
    private Point food;
    private Direction direction;

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        score = 0;
        gameOver = false;
        direction = Direction.RIGHT;

        setPreferredSize(new Dimension(BOARD_WIDTH * 10, BOARD_HEIGHT * 10));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());

        snake = new ArrayList<>();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));

        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(food.x * 10, food.y * 10, 10, 10);

            g.setColor(Color.GREEN);
            for (Point point : snake) {
                g.fillRect(point.x * 10, point.y * 10, 10, 10);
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
        g.drawString(msg, (BOARD_WIDTH * 10 - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * 10 / 2);
    }

    private void checkCollision() {
        Point head = snake.get(0);

        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }

        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        Point head = new Point(snake.get(0));

        switch (direction) {
            case "UP":
                head.y--;
                break;
            case "DOWN":
                head.y++;
                break;
            case "LEFT":
                head.x--;
                break;
            case "RIGHT":
                head.x++;
                break;
        }

        snake.add(0, head);
        if (!head.equals(food)) {
            snake.remove(snake.size() - 1);
        } else {
            score++;
            placeFood();
        }
    }

    private void placeFood() {
        Random random = new Random();
        int x, y;
        do {
            x = random.nextInt(BOARD_WIDTH);
            y = random.nextInt(BOARD_HEIGHT);
        } while (isOccupied(x, y));

        food = new Point(x, y);
    }

    private boolean isOccupied(int x, int y) {
        for (Point point : snake) {
            if (point.x == x && point.y == y) {
                return true;
            }
        }
        return false;
    }

    private void updateGame() {
        checkCollision();
        moveSnake(directionToString(direction));
    }

    private String directionToString(Direction direction) {
        switch (direction) {
            case UP:
                return "UP";
            case DOWN:
                return "DOWN";
            case LEFT:
                return "LEFT";
            case RIGHT:
                return "RIGHT";
            default:
                return "RIGHT";
        }
    }

    private void renderGame() {
        repaint();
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

            if ((key == KeyEvent.VK_LEFT) && (direction != Direction.RIGHT)) {
                direction = Direction.LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != Direction.LEFT)) {
                direction = Direction.RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (direction != Direction.DOWN)) {
                direction = Direction.UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != Direction.UP)) {
                direction = Direction.DOWN;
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

        // Self-test the game logic
        if (!game.selfTest()) {
            System.err.println("Self-test failed!");
            System.exit(1);
        }
    }

    public void startGame() {
        initGame();
    }

    public boolean selfTest() {
        // Basic self-test to ensure game logic is correct
        // This is a simplified test and can be expanded
        moveSnake(directionToString(Direction.RIGHT));
        if (snake.size() != 2) {
            return false;
        }

        moveSnake(directionToString(Direction.DOWN));
        if (snake.size() != 3) {
            return false;
        }

        // Check collision with wall
        for (int i = 0; i < BOARD_WIDTH + 1; i++) {
            moveSnake(directionToString(Direction.RIGHT));
        }
        if (!gameOver) {
            return false;
        }

        return true;
    }
}