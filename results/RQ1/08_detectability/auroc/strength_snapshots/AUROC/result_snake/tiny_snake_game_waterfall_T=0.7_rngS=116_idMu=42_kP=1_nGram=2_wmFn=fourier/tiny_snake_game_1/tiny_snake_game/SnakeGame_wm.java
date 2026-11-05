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

public class SnakeGame {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int CELL_SIZE = 15;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int GAME_SPEED = 150; // milliseconds

    private int[][] gameBoard;
    private List<Point> snake;
    private Point food;
    private int score;
    private boolean gameOver;
    private char currentDirection;
    private Timer timer;
    private Random random;
    private boolean headlessMode;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        if (args.length > 0 && args[0].equals("headless")) {
            game.headlessMode = true;
        }
        game.startGame();
    }

    public SnakeGame() {
        this.gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
        this.snake = new ArrayList<>();
        this.random = new Random();
        this.score = 0;
        this.gameOver = false;
        this.currentDirection = 'R'; // Right
        initializeSnake();
        placeFood();
    }

    public void startGame() {
        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.addKeyListener(new TAdapter());
            frame.add(new BoardPanel());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }
        timer = new Timer(GAME_SPEED, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                if (!headlessMode) {
                    frame.repaint();
                }
            }
        });
        timer.start();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(String.valueOf(currentDirection));
            checkCollision();
        }
    }

    public void renderGame() {
        if (headlessMode) {
            System.out.println("Score: " + score);
            for (int i = 0; i < BOARD_WIDTH; i++) {
                for (int j = 0; j < BOARD_HEIGHT; j++) {
                    if (snake.contains(new Point(i, j))) {
                        System.out.print("S ");
                    } else if (food.equals(new Point(i, j))) {
                        System.out.print("F ");
                    } else {
                        System.out.print(". ");
                    }
                }
                System.out.println();
            }
        }
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check for collision with walls
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        // Check for collision with itself
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }

        // Check for collision with food
        if (head.equals(food)) {
            score++;
            placeFood();
        }
    }

    public void moveSnake(String direction) {
        Point head = new Point(snake.get(0));

        switch (direction) {
            case "U":
                head.y--;
                break;
            case "D":
                head.y++;
                break;
            case "L":
                head.x--;
                break;
            case "R":
                head.x++;
                break;
        }

        snake.add(0, head);
        if (!head.equals(food)) {
            snake.remove(snake.size() - 1);
        }
    }

    public void placeFood() {
        int x, y;
        do {
            x = random.nextInt(BOARD_WIDTH);
            y = random.nextInt(BOARD_HEIGHT);
            food = new Point(x, y);
        } while (snake.contains(food));
    }

    public boolean selfTest() {
        // Basic self-test: Initialize game and check initial conditions
        SnakeGame testGame = new SnakeGame();
        return testGame.snake.size() == INITIAL_SNAKE_LENGTH &&
               testGame.score == 0 &&
               testGame.food != null &&
               !testGame.gameOver;
    }

    private class BoardPanel extends JPanel {
        public BoardPanel() {
            setPreferredSize(new Dimension(BOARD_WIDTH * CELL_SIZE, BOARD_HEIGHT * CELL_SIZE));
            setBackground(Color.BLACK);
            setFocusable(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (!gameOver) {
                g.setColor(Color.RED);
                g.fillRect(food.x * CELL_SIZE, food.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);

                g.setColor(Color.GREEN);
                for (Point point : snake) {
                    g.fillRect(point.x * CELL_SIZE, point.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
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
            g.drawString(msg, (BOARD_WIDTH * CELL_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * CELL_SIZE / 2);
        }
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (currentDirection != 'R')) {
                currentDirection = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (currentDirection != 'L')) {
                currentDirection = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (currentDirection != 'D')) {
                currentDirection = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (currentDirection != 'U')) {
                currentDirection = 'D';
            }
        }
    }

    private void initializeSnake() {
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(BOARD_WIDTH / 2 - i, BOARD_HEIGHT / 2));
        }
    }
}