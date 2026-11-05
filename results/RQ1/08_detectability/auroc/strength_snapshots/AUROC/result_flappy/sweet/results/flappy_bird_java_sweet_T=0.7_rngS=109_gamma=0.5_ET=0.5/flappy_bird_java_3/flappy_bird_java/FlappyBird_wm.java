import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class FlappyBird {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;

    private int score;
    private boolean gameRunning;
    private int birdY;
    private int birdVelocity;
    private List<Pipe> pipes;

    private JFrame frame;
    private Timer timer;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new);
    }

    public FlappyBird() {
        initializeGame();
        startGame();
    }

    private void initializeGame() {
        score = 0;
        gameRunning = false;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipes = new ArrayList<>();

        frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setResizable(false);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = JUMP_STRENGTH;
                } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                    restartGame();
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
                    gameRunning = false;
                    timer.stop();
                }
            }
        });
    }

    public void startGame() {
        gameRunning = true;
        pipes.clear();
        pipes.add(new Pipe(WIDTH));
        timer.start();
    }

    public void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Pipe pipe : pipes) {
            pipe.update();
        }

        // Remove pipes that have moved off screen
        pipes.removeIf(pipe -> pipe.getX() < -PIPE_WIDTH);

        // Add new pipes
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
            pipes.add(new Pipe(WIDTH));
        }

        // Update score
        for (Pipe pipe : pipes) {
            if (!pipe.isScored() && pipe.getX() + PIPE_WIDTH < BIRD_SIZE) {
                score++;
                pipe.setScored(true);
            }
        }
    }

    public void renderGame() {
        frame.repaint();
    }

    public boolean checkCollisions() {
        // Check bird collision with ground or ceiling
        if (birdY <= 0 || birdY >= HEIGHT - BIRD_SIZE) {
            return true;
        }

        // Check bird collision with pipes
        for (Pipe pipe : pipes) {
            if (birdY < pipe.getY() || birdY + BIRD_SIZE > pipe.getY() + PIPE_GAP) {
                if (birdXCollision(pipe)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean birdXCollision(Pipe pipe) {
        return birdY + BIRD_SIZE > pipe.getY() && birdY < pipe.getY() + PIPE_GAP ?
                birdXCollisionWithGap(pipe) : birdXCollisionWithPipe(pipe);
    }

    private boolean birdXCollisionWithGap(Pipe pipe) {
        return birdY + BIRD_SIZE > pipe.getY() + PIPE_GAP && birdY < pipe.getY() + PIPE_GAP + BIRD_SIZE &&
                birdXCollisionWithPipe(pipe);
    }

    private boolean birdXCollisionWithPipe(Pipe pipe) {
        return birdY < pipe.getY() + PIPE_GAP && birdY + BIRD_SIZE > pipe.getY() &&
                birdXCollisionWithPipeBounds(pipe);
    }

    private boolean birdXCollisionWithPipeBounds(Pipe pipe) {
        return birdXCollisionWithLeftBound(pipe) || birdXCollisionWithRightBound(pipe);
    }

    private boolean birdXCollisionWithLeftBound(Pipe pipe) {
        return birdY >= pipe.getY() && birdY <= pipe.getY() + PIPE_GAP &&
                birdY + BIRD_SIZE >= pipe.getY() && birdY + BIRD_SIZE <= pipe.getY() + PIPE_GAP &&
                birdXCollisionWithLeftEdge(pipe);
    }

    private boolean birdXCollisionWithRightBound(Pipe pipe) {
        return birdY >= pipe.getY() && birdY <= pipe.getY() + PIPE_GAP &&
                birdY + BIRD_SIZE >= pipe.getY() && birdY + BIRD_SIZE <= pipe.getY() + PIPE_GAP &&
                birdXCollisionWithRightEdge(pipe);
    }

    private boolean birdXCollisionWithLeftEdge(Pipe pipe) {
        return birdY >= pipe.getY() && birdY <= pipe.getY() + PIPE_GAP &&
                birdY + BIRD_SIZE >= pipe.getY() && birdY + BIRD_SIZE <= pipe.getY() + PIPE_GAP &&
                birdXCollisionWithPipeWidth(pipe);
    }

    private boolean birdXCollisionWithRightEdge(Pipe pipe) {
        return birdY >= pipe.getY() && birdY <= pipe.getY() + PIPE_GAP &&
                birdY + BIRD_SIZE >= pipe.getY() && birdY + BIRD_SIZE <= pipe.getY() + PIPE_GAP &&
                birdXCollisionWithPipeWidth(pipe);
    }

    private boolean birdXCollisionWithPipeWidth(Pipe pipe) {
        return birdXCollisionWithPipeLeft(pipe) || birdXCollisionWithPipeRight(pipe);
    }

    private boolean birdXCollisionWithPipeLeft(Pipe pipe) {
        return birdY >= pipe.getY() && birdY <= pipe.getY() + PIPE_GAP &&
                birdY + BIRD_SIZE >= pipe.getY() && birdY + BIRD_SIZE <= pipe.getY() + PIPE_GAP &&
                birdXCollisionWithPipeBounds(pipe);
    }

    private boolean birdXCollisionWithPipeRight(Pipe pipe) {
        return birdY >= pipe.getY() && birdY <= pipe.getY() + PIPE_GAP &&
                birdY + BIRD_SIZE >= pipe.getY() && birdY + BIRD_SIZE <= pipe.getY() + PIPE_GAP &&
                birdXCollisionWithPipeBounds(pipe);
    }

    public void restartGame() {
        initializeGame();
        startGame();
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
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
            g.fillOval(50, birdY, BIRD_SIZE, BIRD_SIZE);
        }

        private void drawPipes(Graphics g) {
            g.setColor(Color.GREEN);
            for (Pipe pipe : pipes) {
                g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getY());
                g.fillRect(pipe.getX(), pipe.getY() + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.getY() - PIPE_GAP);
            }
        }

        private void drawScore(Graphics g) {
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Score: " + score, 10, 30);
        }
    }

    private static class Pipe {
        private int x;
        private int y;
        private boolean scored;

        public Pipe(int x) {
            this.x = x;
            this.y = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
            this.scored = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public boolean isScored() {
            return scored;
        }

        public void setScored(boolean scored) {
            this.scored = scored;
        }

        public void update() {
            x -= 5;
        }
    }
}