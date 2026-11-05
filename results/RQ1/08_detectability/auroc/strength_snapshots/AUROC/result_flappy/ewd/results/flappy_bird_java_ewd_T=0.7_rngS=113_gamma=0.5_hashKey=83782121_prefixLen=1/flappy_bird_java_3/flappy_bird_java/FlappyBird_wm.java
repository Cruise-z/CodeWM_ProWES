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
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private JFrame frame;
    private Timer timer;
    private Bird bird;
    private Pipe pipe;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setResizable(false);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    bird.flap();
                }
            }
        });
        frame.getContentPane().add(new GamePanel());
        frame.setVisible(true);

        bird = new Bird();
        pipe = new Pipe();
        score = 0;
        gameRunning = true;
    }

    public void startGame() {
        timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                if (checkCollisions()) {
                    timer.stop();
                    restartGame();
                }
            }
        });
        timer.start();
    }

    public void updateGame() {
        bird.update();
        pipe.update();
        if (pipe.getX() < -PIPE_WIDTH) {
            pipe.reset();
            score++;
        }
    }

    public void renderGame() {
        frame.repaint();
    }

    public boolean checkCollisions() {
        return bird.collidesWith(pipe);
    }

    public void restartGame() {
        bird.reset();
        pipe.reset();
        score = 0;
        gameRunning = true;
        timer.restart();
    }

    public void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test
        assert bird.getY() >= 0 : "Bird's y-coordinate should not be negative";
        System.out.println("All tests passed.");
    }

    private class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            drawBackground(g);
            drawBird(g);
            drawPipe(g);
            drawScore(g);
        }

        private void drawBackground(Graphics g) {
            g.setColor(Color.CYAN);
            g.fillRect(0, 0, WIDTH, HEIGHT / 2);
            g.setColor(Color.GREEN);
            g.fillRect(0, HEIGHT / 2, WIDTH, HEIGHT / 2);
        }

        private void drawBird(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(bird.getX(), bird.getY(), bird.getSize(), bird.getSize());
        }

        private void drawPipe(Graphics g) {
            g.setColor(Color.GREEN);
            // Draw top pipe
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            // Draw bottom pipe
            g.fillRect(pipe.getX(), pipe.getBottomY(), PIPE_WIDTH, HEIGHT - pipe.getBottomY());
        }

        private void drawScore(Graphics g) {
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Score: " + score, 10, 30);
        }
    }

    private static class Bird {
        private static final int SIZE = 30;
        private static final int INITIAL_Y = HEIGHT / 2;
        private static final int INITIAL_X = WIDTH / 4;

        private int x;
        private int y;
        private int velocityY;

        public Bird() {
            reset();
        }

        public void update() {
            y += velocityY;
            velocityY += GRAVITY;
        }

        public void flap() {
            velocityY = FLAP_STRENGTH;
        }

        public boolean collidesWith(Pipe pipe) {
            return x + SIZE > pipe.getX() && x < pipe.getX() + PIPE_WIDTH &&
                   (y < pipe.getTopHeight() || y + SIZE > pipe.getBottomY());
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

        public void reset() {
            x = INITIAL_X;
            y = INITIAL_Y;
            velocityY = 0;
        }
    }

    private static class Pipe {
        private static final int INITIAL_X = WIDTH;
        private static final int MIN_HEIGHT = 50;
        private static final int MAX_HEIGHT = HEIGHT / 2 - PIPE_GAP / 2;

        private int x;
        private int topHeight;

        public Pipe() {
            reset();
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public int getX() {
            return x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public int getBottomY() {
            return topHeight + PIPE_GAP;
        }

        public void reset() {
            x = INITIAL_X;
            topHeight = MIN_HEIGHT + (int) (Math.random() * (MAX_HEIGHT - MIN_HEIGHT));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                FlappyBird game = new FlappyBird();
                game.startGame();
                game.runTests();
            }
        });
    }
}