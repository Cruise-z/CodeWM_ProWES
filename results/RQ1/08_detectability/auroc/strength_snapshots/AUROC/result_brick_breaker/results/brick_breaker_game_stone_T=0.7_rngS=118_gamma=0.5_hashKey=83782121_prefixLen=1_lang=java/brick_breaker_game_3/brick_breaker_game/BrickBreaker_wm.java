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
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_DIAMETER = 20;
    private static final int BALL_SPEED = 5;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 50) / BRICK_COLUMNS;
    private static final int BRICK_HEIGHT = 20;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        setFocusable(true);
        addKeyListener(this);
        setBackground(Color.BLACK);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2);

        for (int i = 0; i < BRICK_COLUMNS; i++) {
            for (int j = 0; j < BRICK_ROWS; j++) {
                bricks.add(new Brick(i * BRICK_WIDTH + 30, j * BRICK_HEIGHT + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        paddle.draw(g);
        ball.draw(g);
        for (Brick brick : bricks) {
            brick.draw(g);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);

        if (lives == 0) {
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 120, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.getX() <= 0 || ball.getX() >= WIDTH - BALL_DIAMETER) {
            ball.reverseX();
        }
        if (ball.getY() <= 0) {
            ball.reverseY();
        }
        if (ball.intersects(paddle)) {
            ball.reverseY();
        }
        if (ball.getY() > HEIGHT - BALL_DIAMETER) {
            lives--;
            if (lives > 0) {
                ball.resetPosition(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2);
            }
        }

        for (Brick brick : bricks) {
            if (brick.isBroken()) {
                continue;
            }
            if (ball.intersects(brick)) {
                ball.reverseY();
                brick.breakBrick();
                score += 10;
            }
        }

        if (bricks.stream().allMatch(Brick::isBroken)) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "You Win!", "Congratulations", JOptionPane.INFORMATION_MESSAGE);
            System.exit(ABORT);
        }
    }

    private void restartGame() {
        initializeGame();
        timer.start();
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
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (key == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.add(game);
        frame.setVisible(true);
    }

    class Brick {
        private boolean isBroken;
        private int x, y;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void draw(Graphics g) {
            if (!isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    class Paddle {
        private int positionX;

        public Paddle(int x, int y) {
            this.positionX = x;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, HEIGHT - 50, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 10;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, HEIGHT - 50, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    class Ball {
        private int positionX, positionY;
        private int velocityX, velocityY;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = BALL_SPEED;
            this.velocityY = -BALL_SPEED;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce() {
            velocityX = -velocityX;
            velocityY = -velocityY;
        }

        public void reverseX() {
            velocityX = -velocityX;
        }

        public void reverseY() {
            velocityY = -velocityY;
        }

        public void resetPosition(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = BALL_SPEED;
            velocityY = -BALL_SPEED;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }

        public boolean intersects(Rectangle rect) {
            return getBounds().intersects(rect);
        }

        public int getX() {
            return positionX;
        }

        public int getY() {
            return positionY;
        }
    }
}