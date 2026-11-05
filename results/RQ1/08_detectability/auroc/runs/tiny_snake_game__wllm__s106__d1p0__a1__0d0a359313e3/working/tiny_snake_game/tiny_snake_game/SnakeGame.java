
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
    private static final int ALL_DOTS = BOARD_WIDTH * BOARD_HEIGHT;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.initGame();
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        direction = 'R';
        score = 0;
        gameOver = false;
        random = new Random();
        placeFood();
        timer.start();
    }

    public void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);
        setPreferredSize(new Dimension(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE));
        timer = new Timer(DELAY, this);
        startGame();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake();
            checkCollision();
        }
    }

    public void renderGame() {
        Graphics g = this.getGraphics();
        draw(g);
        g.dispose();
    }

    public void checkCollision() {
        // Check for collision with the snake itself
        for (int i = snake.size() - 1; i > 0; i--) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
            }
        }

        // Check for collision with the wall
        if (snake.get(0).x < 0 || snake.get(0).x >= BOARD_WIDTH || snake.get(0).y < 0 || snake.get(0).y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake() {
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

        // Check if the snake has eaten the food
        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void placeFood() {
        int x, y;
        do {
            x = random.nextInt(RAND_POS);
            y = random.nextInt(RAND_POS);
        } while (isOnSnake(x, y));

        food = new Point(x, y);
    }

    private boolean isOnSnake(int x, int y) {
        for (Point point : snake) {
            if (point.x == x && point.y == y) {
                return true;
            }
        }
        return false;
    }

    public void selfTest() {
        // Simple self-test to ensure basic game mechanics work
        startGame();
        moveSnake();
        checkCollision();
        System.out.println("Self-test completed: " + !gameOver);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.red);
            g.fillRect(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.green);
                g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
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

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        renderGame();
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
}