import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private JFrame frame;
    private Timer timer;
    private int score;
    private boolean gameRunning;
    private Bird bird;
    private Pipe pipe;

    public FlappyBird() {
        this.score = 0;
        this.gameRunning = false;
        this.bird = new Bird();
        this.pipe = new Pipe();

        initializeFrame();
        initializeTimer();
        initializeListeners();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new);
    }

    public void startGame() {
        if (!gameRunning) {
            gameRunning = true;
            score = 0;
            bird.reset();
            pipe.reset();
            timer.start();
        }
    }

    public void updateGame() {
        if (gameRunning) {
            bird.update();
            pipe.update();
            if (checkCollisions()) {
                restartGame();
            }
            if (pipe.isOffScreen()) {
                pipe.reset();
                score++;
            }
        }
    }

    public void renderGame() {
        frame.repaint();
    }

    public boolean checkCollisions() {
        return bird.intersects(pipe.getTopPipe()) || bird.intersects(pipe.getBottomPipe()) || bird.getY() <= 0 || bird.getY() >= HEIGHT;
    }

    public void restartGame() {
        gameRunning = false;
        timer.stop();
    }

    public void runTests() {
        // Placeholder for running tests
        System.out.println("Running tests...");
    }

    private void initializeFrame() {
        frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.add(new GamePanel());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void initializeTimer() {
        timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
            }
        });
    }

    private void initializeListeners() {
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    bird.jump();
                } else if (e.getKeyCode() == KeyEvent.VK_ENTER && !gameRunning) {
                    startGame();
                }
            }
        });
    }

    private class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            drawBackground(g);
            drawBird(g);
            drawPipes(g);
            drawScore(g);
        }

        private void drawBackground(Graphics g) {
            g.setColor(Color.CYAN);
            g.fillRect(0, 0, WIDTH, HEIGHT);
        }

        private void drawBird(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(bird.getX(), bird.getY(), bird.getSize(), bird.getSize());
        }

        private void drawPipes(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());
        }

        private void drawScore(Graphics g) {
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Score: " + score, 10, 30);
        }
    }

    private static class Bird {
        private static final int SIZE = 30;
        private int x;
        private int y;
        private int velocity;

        public Bird() {
            reset();
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getSize() {
            return SIZE;
        }

        public void update() {
            y += velocity;
            velocity += GRAVITY;
        }

        public void jump() {
            velocity = JUMP_STRENGTH;
        }

        public void reset() {
            x = WIDTH / 4;
            y = HEIGHT / 2;
            velocity = 0;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, SIZE, SIZE);
        }

        public boolean intersects(Rectangle rect) {
            return getBounds().intersects(rect);
        }
    }

    private static class Pipe {
        private static final int MIN_HEIGHT = 100;
        private static final int MAX_HEIGHT = 300;
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe() {
            reset();
        }

        public int getX() {
            return x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public int getBottomHeight() {
            return bottomHeight;
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public void reset() {
            x = WIDTH;
            topHeight = (int) (Math.random() * (MAX_HEIGHT - MIN_HEIGHT) + MIN_HEIGHT);
            bottomHeight = topHeight + PIPE_GAP;
        }

        public Rectangle getTopPipe() {
            return new Rectangle(x, 0, PIPE_WIDTH, topHeight);
        }

        public Rectangle getBottomPipe() {
            return new Rectangle(x, bottomHeight, PIPE_WIDTH, HEIGHT - bottomHeight);
        }

        public boolean isOffScreen() {
            return x + PIPE_WIDTH < 0;
        }
    }
}