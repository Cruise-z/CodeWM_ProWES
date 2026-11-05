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
        score = 0;
        gameRunning = true;
        bird = new Bird();
        pipe = new Pipe();

        frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setResizable(false);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    bird.jump();
                }
            }
        });
        frame.getContentPane().add(new GamePanel());
        frame.setVisible(true);

        timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                if (checkCollisions()) {
                    restartGame();
                }
            }
        });
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        bird.update();
        pipe.update();
    }

    public void renderGame() {
        frame.repaint();
    }

    public boolean checkCollisions() {
        return bird.collidesWith(pipe);
    }

    public void restartGame() {
        score = 0;
        bird.reset();
        pipe.reset();
    }

    public void runTests() {
        // Implement self-test suite here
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

    private class Bird {
        private static final int SIZE = 30;
        private int x;
        private int y;
        private int velocityY;

        public Bird() {
            reset();
        }

        public void update() {
            velocityY += GRAVITY;
            y += velocityY;
            if (y < 0) {
                y = 0;
                velocityY = 0;
            } else if (y > HEIGHT - SIZE) {
                y = HEIGHT - SIZE;
                velocityY = 0;
            }
        }

        public void jump() {
            velocityY = JUMP_STRENGTH;
        }

        public boolean collidesWith(Pipe pipe) {
            return x + SIZE > pipe.getX() && x < pipe.getX() + PIPE_WIDTH &&
                   (y < pipe.getTopHeight() || y + SIZE > pipe.getTopHeight() + PIPE_GAP);
        }

        public void reset() {
            x = WIDTH / 4;
            y = HEIGHT / 2;
            velocityY = 0;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, SIZE, SIZE);
        }
    }

    private class Pipe {
        private static final int TOP_HEIGHT_MIN = 50;
        private static final int TOP_HEIGHT_MAX = HEIGHT - PIPE_GAP - 50;
        private int x;
        private int topHeight;

        public Pipe() {
            reset();
        }

        public void update() {
            x -= PIPE_SPEED;
            if (x + PIPE_WIDTH < 0) {
                reset();
                score++;
            }
        }

        public int getX() {
            return x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public void reset() {
            x = WIDTH;
            topHeight = TOP_HEIGHT_MIN + (int) (Math.random() * (TOP_HEIGHT_MAX - TOP_HEIGHT_MIN));
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, 0, PIPE_WIDTH, topHeight);
            g.fillRect(x, topHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - topHeight - PIPE_GAP);
        }
    }

    private class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            bird.draw(g);
            pipe.draw(g);
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Score: " + score, 10, 30);
            if (!gameRunning) {
                g.drawString("Game Over! Press Space to Restart", WIDTH / 2 - 150, HEIGHT / 2);
            }
        }
    }
}