import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = WIDTH / BRICK_COLS;
    private static final int BRICK_HEIGHT = 20;
    private static final int DELAY = 10;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;
    private boolean isRunning;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle();
        ball = new Ball();

        createBricks();
        timer = new Timer(DELAY, this);
        timer.start();
        isRunning = true;
    }

    private void createBricks() {
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH, row * BRICK_HEIGHT));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (isRunning) {
            drawScore(g);
            drawLives(g);
            drawBricks(g);
            drawPaddle(g);
            drawBall(g);
        } else {
            gameOver(g);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 20));
        g.drawString("Score: " + score, 30, 30);
    }

    private void drawLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 20));
        g.drawString("Lives: " + lives, WIDTH - 150, 30);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
                g.setColor(Color.BLACK);
                g.drawRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getPositionX(), HEIGHT - PADDLE_HEIGHT - 20, PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), BALL_SIZE, BALL_SIZE);
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 40));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        g.setFont(new Font("Verdana", Font.BOLD, 20));
        g.drawString("Press Enter to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 30);
    }

    private void startGame() {
        lives = 3;
        score = 0;
        bricks.clear();
        createBricks();
        paddle.resetPosition();
        ball.resetPosition();
        isRunning = true;
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        // Check collision with walls
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - BALL_SIZE) {
            ball.bounceHorizontal();
        }
        if (ball.getPositionY() <= 0) {
            ball.bounceVertical();
        }
        if (ball.getPositionY() >= HEIGHT - BALL_SIZE) {
            lives--;
            if (lives == 0) {
                isRunning = false;
            } else {
                ball.resetPosition();
            }
        }

        // Check collision with paddle
        if (ball.getPositionY() + BALL_SIZE >= HEIGHT - PADDLE_HEIGHT - 20 &&
            ball.getPositionX() + BALL_SIZE >= paddle.getPositionX() &&
            ball.getPositionX() <= paddle.getPositionX() + PADDLE_WIDTH) {
            ball.bounceVertical();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken() &&
                ball.getPositionX() + BALL_SIZE > brick.getX() &&
                ball.getPositionX() < brick.getX() + BRICK_WIDTH &&
                ball.getPositionY() + BALL_SIZE > brick.getY() &&
                ball.getPositionY() < brick.getY() + BRICK_HEIGHT) {
                brick.breakBrick();
                ball.bounceVertical();
                score += 10;
            }
        }

        // Check if all bricks are broken
        if (bricks.stream().allMatch(Brick::isBroken)) {
            startGame();
        }
    }

    private void restartGame() {
        startGame();
    }

    private void runTests() {
        // Placeholder for self-testing logic
        System.out.println("Running tests...");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (isRunning) {
            updateGame();
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        }
        if (key == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
        if (key == KeyEvent.VK_ENTER && !isRunning) {
            restartGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Run tests
        game.runTests();
    }

    class Brick {
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        private int positionX;

        public Paddle() {
            resetPosition();
        }

        public int getPositionX() {
            return positionX;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 20;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 20;
            }
        }

        public void resetPosition() {
            positionX = WIDTH / 2 - PADDLE_WIDTH / 2;
        }
    }

    class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball() {
            resetPosition();
            velocityX = 2;
            velocityY = 2;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounceHorizontal() {
            velocityX = -velocityX;
        }

        public void bounceVertical() {
            velocityY = -velocityY;
        }

        public void resetPosition() {
            positionX = WIDTH / 2 - BALL_SIZE / 2;
            positionY = HEIGHT - PADDLE_HEIGHT - BALL_SIZE - 40;
        }
    }
}