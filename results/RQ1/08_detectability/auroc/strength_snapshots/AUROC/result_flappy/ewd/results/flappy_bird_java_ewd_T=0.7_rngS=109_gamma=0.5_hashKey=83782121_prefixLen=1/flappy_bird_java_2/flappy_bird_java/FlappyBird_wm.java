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

    private int score;
    private boolean gameRunning;
    private Timer timer;
    private Bird bird;
    private Pipe pipe;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new);
    }

    public FlappyBird() {
        JFrame frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setResizable(false);
        frame.add(this);
        frame.setVisible(true);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    bird.jump();
                }
            }
        });

        setFocusable(true);
        setFocusTraversalKeysEnabled(false);

        startGame();
    }

    public void startGame() {
        score = 0;
        gameRunning = true;
        bird = new Bird();
        pipe = new Pipe();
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
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        return bird.collidesWith(pipe);
    }

    public void restartGame() {
        JOptionPane.showMessageDialog(this, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        startGame();
    }

    public void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test: Check if bird jumps correctly
        bird.jump();
        assert bird.velocity == JUMP_STRENGTH : "Bird jump failed!";
        System.out.println("All tests passed.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        bird.draw(g);
        pipe.draw(g);
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private class Bird {
        private static final int SIZE = 30;
        private int x;
        private int y;
        private int velocity;

        public Bird() {
            x = WIDTH / 4;
            y = HEIGHT / 2;
            velocity = 0;
        }

        public void jump() {
            velocity = JUMP_STRENGTH;
        }

        public void update() {
            velocity += GRAVITY;
            y += velocity;
            if (y >= HEIGHT - SIZE) {
                y = HEIGHT - SIZE;
                velocity = 0;
            } else if (y <= 0) {
                y = 0;
                velocity = 0;
            }
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, SIZE, SIZE);
        }

        public boolean collidesWith(Pipe pipe) {
            return x + SIZE > pipe.getX() && x < pipe.getX() + PIPE_WIDTH &&
                   (y < pipe.getYTop() + PIPE_GAP || y + SIZE > pipe.getYTop() + PIPE_GAP);
        }
    }

    private class Pipe {
        private int x;
        private int yTop;

        public Pipe() {
            x = WIDTH;
            yTop = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 25;
        }

        public void update() {
            x -= PIPE_SPEED;
            if (x + PIPE_WIDTH < 0) {
                x = WIDTH;
                yTop = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 25;
                score++;
            }
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, 0, PIPE_WIDTH, yTop);
            g.fillRect(x, yTop + PIPE_GAP, PIPE_WIDTH, HEIGHT - yTop - PIPE_GAP);
        }

        public int getX() {
            return x;
        }

        public int getYTop() {
            return yTop;
        }
    }
}