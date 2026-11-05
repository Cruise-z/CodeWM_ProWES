import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame {
    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;
    private static final int FOOD_VALUE = 1;
    private static final int SNAKE_BODY_VALUE = 2;
    private static final int INITIAL_SNAKE_LENGTH = 3;

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private List<int[]> snakePositions = new ArrayList<>();
    private int[] foodPosition;
    private String currentDirection = "RIGHT";
    private Random random = new Random();
    private boolean headlessMode = false;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();

        // Check for headless mode argument
        for (String arg : args) {
            if ("-headless".equals(arg)) {
                game.headlessMode = true;
                break;
            }
        }

        game.mainMenuLoop();
    }

    public void startGame() {
        initializeGameBoard();
        spawnSnake();
        placeFood();
        if (!headlessMode) {
            setupGui();
        }
    }

    public void updateGame() {
        moveSnake(currentDirection);
        checkCollision();
    }

    public void renderGame() {
        // Only render if not in headless mode
        if (!headlessMode) {
            repaint();
        }
    }

    public void checkCollision() {
        int[] headPosition = snakePositions.get(0);
        int headX = headPosition[0];
        int headY = headPosition[1];

        // Check for boundary collision
        if (headX < 0 || headX >= BOARD_WIDTH || headY < 0 || headY >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }

        // Check for self-collision
        for (int i = 1; i < snakePositions.size(); i++) {
            if (headX == snakePositions.get(i)[0] && headY == snakePositions.get(i)[1]) {
                gameOver = true;
                return;
            }
        }

        // Check for food collision
        if (headX == foodPosition[0] && headY == foodPosition[1]) {
            score += FOOD_VALUE;
            snakePositions.add(new int[]{foodPosition[0], foodPosition[1]});
            placeFood();
        }
    }

    public void moveSnake(String direction) {
        int headX = snakePositions.get(0)[0];
        int headY = snakePositions.get(0)[1];

        switch (direction) {
            case "UP":
                if (currentDirection.equals("DOWN")) break;
                snakePositions.add(0, new int[]{headX, headY - 1});
                break;
            case "DOWN":
                if (currentDirection.equals("UP")) break;
                snakePositions.add(0, new int[]{headX, headY + 1});
                break;
            case "LEFT":
                if (currentDirection.equals("RIGHT")) break;
                snakePositions.add(0, new int[]{headX - 1, headY});
                break;
            case "RIGHT":
                if (currentDirection.equals("LEFT")) break;
                snakePositions.add(0, new int[]{headX + 1, headY});
                break;
            default:
                return;
        }
        currentDirection = direction;
        snakePositions.remove(snakePositions.size() - 1);
    }

    public void placeFood() {
        do {
            foodPosition = new int[]{random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT)};
        } while (isPositionOccupied(foodPosition));
    }

    public boolean selfTest() {
        // Simple test to ensure the game can start and handle a basic scenario
        startGame();
        moveSnake("RIGHT");
        moveSnake("DOWN");
        moveSnake("DOWN");
        return !gameOver && score == FOOD_VALUE && snakePositions.size() == INITIAL_SNAKE_LENGTH + 1;
    }

    private void initializeGameBoard() {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                gameBoard[y][x] = 0; // 0 indicates empty space
            }
        }
    }

    private void spawnSnake() {
        snakePositions.clear();
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snakePositions.add(new int[]{BOARD_WIDTH / 2, BOARD_HEIGHT / 2 + i});
        }
    }

    private boolean isPositionOccupied(int[] position) {
        for (int[] snakePart : snakePositions) {
            if (snakePart[0] == position[0] && snakePart[1] == position[1]) {
                return true;
            }
        }
        return false;
    }

    private void setupGui() {
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
        frame.setResizable(false);
        frame.getContentPane().add(new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawGameBoard(g);
            }
        });
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:
                        currentDirection = "UP";
                        break;
                    case KeyEvent.VK_DOWN:
                        currentDirection = "DOWN";
                        break;
                    case KeyEvent.VK_LEFT:
                        currentDirection = "LEFT";
                        break;
                    case KeyEvent.VK_RIGHT:
                        currentDirection = "RIGHT";
                        break;
                }
            }
        });
        frame.setVisible(true);

        // Main game loop
        while (!gameOver) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            updateGame();
            frame.repaint();
        }
    }

    private void drawGameBoard(Graphics g) {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                if (x == foodPosition[0] && y == foodPosition[1]) {
                    g.setColor(Color.RED);
                } else if (isPositionInSnake(x, y)) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(Color.BLACK);
                }
                g.fillRect(x * 20, y * 20, 20, 20);
                g.setColor(Color.GRAY);
                g.drawRect(x * 20, y * 20, 20, 20);
            }
        }
    }

    private boolean isPositionInSnake(int x, int y) {
        for (int[] position : snakePositions) {
            if (position[0] == x && position[1] == y) {
                return true;
            }
        }
        return false;
    }

    private void mainMenuLoop() {
        // Simple command line menu for headless mode
        if (headlessMode) {
            System.out.println("Headless Mode");
            startGame();

            while (!gameOver) {
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                updateGame();

                // Print game board
                printGameBoard();
            }
            System.out.println("Game Over! Your Score: " + score);
        } else {
            startGame(); // Start GUI game if not headless
        }
    }

    private void printGameBoard() {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                if (x == foodPosition[0] && y == foodPosition[1]) {
                    System.out.print("F ");
                } else if (isPositionInSnake(x, y)) {
                    System.out.print("S ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
        System.out.println("Score: " + score);
    }
}