import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {
    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int DELAY = 10;

    public BrickBreaker() {
        initializeGame();
        addKeyListener(this);
        setFocusable(true);
        setBackground(Color.BLACK);
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 40);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        // Initialize bricks
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 15; col++) {
                bricks.add(new Brick(col * 40 + 30, row * 20 + 50));
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        drawGame();
    }

    private void updateGame() {
        ball.move();
        paddle.updatePosition();
    }

    private void checkCollisions() {
        // Check collision with walls
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= getWidth()) {
            ball.bounceHorizontal();
        }
        if (ball.getPositionY() <= 0) {
            ball.bounceVertical();
        }
        if (ball.getPositionY() >= getHeight()) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.resetPosition();
            }
        }

        // Check collision with paddle
        if (ball.getBounds().intersects(paddle.getBounds())) {
            ball.bounceVertical();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.getBounds().intersects(brick.getBounds())) {
                brick.breakBrick();
                score += 10;
                ball.bounceVertical();
            }
        }
    }

    private void drawGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBricks(g);
        drawPaddle(g);
        drawBall(g);
        drawScoreAndLives(g);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(brick.getX(), brick.getY(), Brick.WIDTH, Brick.HEIGHT);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getPositionX(), paddle.getPositionY(), Paddle.WIDTH, Paddle.HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), Ball.SIZE, Ball.SIZE);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    public void restartGame() {
        initializeGame();
    }

    public void runTests() {
        // Placeholder for tests
    }

    @Override
    public void keyPressed(KeyEvent e) {
        paddle.keyPressed(e);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        paddle.keyReleased(e);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    class Brick {
        private static final int WIDTH = 40;
        private static final int HEIGHT = 20;
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void breakBrick() {
            this.isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, WIDTH, HEIGHT);
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }

    class Paddle {
        private static final int WIDTH = 100;
        private static final int HEIGHT = 20;
        private int positionX;
        private int positionY;
        private int velocityX;
        private static final int VELOCITY = 5;

        public Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 0;
        }

        public void moveLeft() {
            velocityX = -VELOCITY;
        }

        public void moveRight() {
            velocityX = VELOCITY;
        }

        public void updatePosition() {
            positionX += velocityX;
            if (positionX < 0) {
                positionX = 0;
            }
            if (positionX > WIDTH - WIDTH) {
                positionX = WIDTH - WIDTH;
            }
        }

        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                moveLeft();
            }
            if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                moveRight();
            }
        }

        public void keyReleased(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_RIGHT) {
                velocityX = 0;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, WIDTH, HEIGHT);
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }
    }

    class Ball {
        private static final int SIZE = 20;
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 2;
            this.velocityY = 2;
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
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, SIZE, SIZE);
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }
    }
}