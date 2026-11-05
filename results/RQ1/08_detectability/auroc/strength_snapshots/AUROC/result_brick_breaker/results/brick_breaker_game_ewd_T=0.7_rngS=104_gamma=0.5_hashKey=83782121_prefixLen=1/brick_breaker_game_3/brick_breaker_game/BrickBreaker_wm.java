import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements KeyListener, ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BALL_DIAMETER = 20;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 10;
    private static final int DELAY = 10;

    private Timer timer;
    private boolean play = false;
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public BrickBreaker() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        bricks = new ArrayList<>();

        initializeBricks();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeBricks() {
        bricks.clear();
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 30, i * BRICK_HEIGHT + 50));
            }
        }
    }

    public void startGame() {
        play = true;
        ball.setVelocityX(-1);
        ball.setVelocityY(-2);
    }

    public void updateGame() {
        if (play) {
            ball.move();
            checkCollisions();

            if (bricks.isEmpty()) {
                play = false;
                timer.stop();
                JOptionPane.showMessageDialog(this, "You Win!", "Victory", JOptionPane.INFORMATION_MESSAGE);
            } else if (lives == 0) {
                play = false;
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over", "Defeat", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void drawGame(Graphics g) {
        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.BLUE);
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g.setColor(Color.RED);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), BALL_DIAMETER, BALL_DIAMETER);

        // Draw score
        g.setColor(Color.WHITE);
        g.setFont(new Font("serif", Font.BOLD, 25));
        g.drawString("Score: " + score, 590, 30);

        // Draw lives
        g.drawString("Lives: " + lives, 590, 50);

        if (!play) {
            g.setColor(Color.YELLOW);
            g.setFont(new Font("serif", Font.BOLD, 30));
            g.drawString("Press Enter to Restart", 260, 300);
        }

        g.dispose();
    }

    public void checkCollisions() {
        // Check collision with bottom wall
        if (ball.getPositionY() > HEIGHT - BALL_DIAMETER) {
            lives--;
            if (lives > 0) {
                play = false;
                ball.setVelocityX(0);
                ball.setVelocityY(0);
            } else {
                play = false;
                timer.stop();
            }
        }

        // Check collision with top wall
        if (ball.getPositionY() < 0) {
            ball.setVelocityY(-ball.getVelocityY());
        }

        // Check collision with left and right walls
        if (ball.getPositionX() < 0 || ball.getPositionX() > WIDTH - BALL_DIAMETER) {
            ball.setVelocityX(-ball.getVelocityX());
        }

        // Check collision with paddle
        if (new Rectangle(ball.getPositionX(), ball.getPositionY(), BALL_DIAMETER, BALL_DIAMETER).intersects(
                new Rectangle(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT))) {
            ball.setVelocityY(-ball.getVelocityY());
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                Rectangle brickRect = new Rectangle(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
                Rectangle ballRect = new Rectangle(ball.getPositionX(), ball.getPositionY(), BALL_DIAMETER, BALL_DIAMETER);

                if (ballRect.intersects(brickRect)) {
                    brick.breakBrick();
                    score += 5;

                    int ballLeft = ballRect.x;
                    int ballHeight = ballRect.height;
                    int ballWidth = ballRect.width;
                    int ballTop = ballRect.y;

                    Point pointRight = new Point(ballLeft + ballWidth + 1, ballTop);
                    Point pointLeft = new Point(ballLeft - 1, ballTop);
                    Point pointTop = new Point(ballLeft, ballTop - 1);
                    Point pointBottom = new Point(ballLeft, ballTop + ballHeight + 1);

                    if (!brickRect.contains(pointRight)) {
                        ball.setVelocityX(-ball.getVelocityX());
                    } else if (!brickRect.contains(pointLeft)) {
                        ball.setVelocityX(-ball.getVelocityX());
                    }

                    if (!brickRect.contains(pointTop)) {
                        ball.setVelocityY(-ball.getVelocityY());
                    } else if (!brickRect.contains(pointBottom)) {
                        ball.setVelocityY(-ball.getVelocityY());
                    }
                }
            }
        }
    }

    public void restartGame() {
        initializeBricks();
        score = 0;
        lives = 3;
        paddle.resetPosition();
        ball.resetPosition();
        play = true;
    }

    public void runTests() {
        // Implement test cases here
        System.out.println("Running tests...");
        // Example test: Check initial score
        assert score == 0 : "Initial score should be 0";
        System.out.println("Test passed: Initial score");
        // Add more tests as necessary
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            if (paddle.getPositionX() >= WIDTH - PADDLE_WIDTH) {
                paddle.setPositionX(WIDTH - PADDLE_WIDTH);
            } else {
                moveRight();
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            if (paddle.getPositionX() < 0) {
                paddle.setPositionX(0);
            } else {
                moveLeft();
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!play) {
                startGame();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    public void moveLeft() {
        paddle.moveLeft();
    }

    public void moveRight() {
        paddle.moveRight();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        BrickBreaker game = new BrickBreaker();

        frame.setBounds(10, 10, WIDTH, HEIGHT);
        frame.setTitle("Brick Breaker");
        frame.setResizable(false);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(game);
    }

    private class Brick {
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

    private class Paddle {
        private int positionX;
        private static final int POSITION_Y = HEIGHT - 50;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return POSITION_Y;
        }

        public void moveLeft() {
            positionX -= 20;
        }

        public void moveRight() {
            positionX += 20;
        }

        public void resetPosition() {
            positionX = (WIDTH - PADDLE_WIDTH) / 2;
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = -1;
            this.velocityY = -2;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public int getVelocityX() {
            return velocityX;
        }

        public int getVelocityY() {
            return velocityY;
        }

        public void setVelocityX(int velocityX) {
            this.velocityX = velocityX;
        }

        public void setVelocityY(int velocityY) {
            this.velocityY = velocityY;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce() {
            velocityX = -velocityX;
            velocityY = -velocityY;
        }

        public void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = -1;
            velocityY = -2;
        }
    }
}