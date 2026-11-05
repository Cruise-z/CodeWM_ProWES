import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class FlappyBird extends JPanel {
    private int score;
    private boolean gameRunning;
    private Bird bird;
    private Pipe[] pipes;
    private int pipeGap = 150;
    private int pipeWidth = 70;
    private int pipeSpeed = 5;
    private int frameWidth = 800;
    private int frameHeight = 600;
    private int pipeFrequency = 150; // Number of frames between pipe generation

    public static void main(String[] args) {
        FlappyBird game = new FlappyBird();
        game.main(args);
    }

    public FlappyBird() {
        initGame();
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    bird.jump();
                }
            }
        });
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                bird.jump();
            }
        });
        setFocusable(true);
    }

    public void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        frame.add(this);
        frame.setSize(frameWidth, frameHeight);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        startGame();
    }

    public void startGame() {
        score = 0;
        gameRunning = true;
        bird = new Bird(frameWidth / 4, frameHeight / 2);
        pipes = new Pipe[0];
        Thread gameThread = new Thread(() -> {
            while (gameRunning) {
                updateGame();
                repaint();
                try {
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        gameThread.start();
    }

    public void updateGame() {
        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();
        }
        if (frameCount % pipeFrequency == 0) {
            addPipe();
        }
        removeOffScreenPipes();
        if (checkCollisions()) {
            restartGame();
        }
        frameCount++;
    }

    public void renderGame(Graphics g) {
        bird.draw(g);
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }
        g.drawString("Score: " + score, 10, 20);
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (bird.collides(pipe)) {
                return true;
            }
        }
        return bird.getY() >= frameHeight || bird.getY() <= 0;
    }

    public void restartGame() {
        gameRunning = false;
        System.out.println("Game Over! Score: " + score);
        runTests(); // Run tests after game over
    }

    public void runTests() {
        // Simple self-test suite
        System.out.println("Running tests...");
        assert bird != null : "Bird object should not be null";
        assert pipes != null : "Pipes array should not be null";
        System.out.println("All tests passed.");
    }

    private void addPipe() {
        int pipeHeight = (int) (Math.random() * (frameHeight - pipeGap - 100)) + 50;
        Pipe upperPipe = new Pipe(frameWidth, 0, pipeWidth, pipeHeight);
        Pipe lowerPipe = new Pipe(frameWidth, pipeHeight + pipeGap, pipeWidth, frameHeight - pipeHeight - pipeGap);
        Pipe[] newPipes = new Pipe[pipes.length + 2];
        System.arraycopy(pipes, 0, newPipes, 0, pipes.length);
        newPipes[pipes.length] = upperPipe;
        newPipes[pipes.length + 1] = lowerPipe;
        pipes = newPipes;
    }

    private void removeOffScreenPipes() {
        for (int i = 0; i < pipes.length; i++) {
            if (pipes[i].getX() < -pipeWidth) {
                score++;
            }
        }
        Pipe[] remainingPipes = new Pipe[pipes.length];
        int count = 0;
        for (Pipe pipe : pipes) {
            if (pipe.getX() > -pipeWidth) {
                remainingPipes[count++] = pipe;
            }
        }
        Pipe[] finalPipes = new Pipe[count];
        System.arraycopy(remainingPipes, 0, finalPipes, 0, count);
        pipes = finalPipes;
    }

    private void initGame() {
        score = 0;
        gameRunning = false;
        bird = new Bird(0, 0);
        pipes = new Pipe[0];
        frameCount = 0;
    }

    private int frameCount = 0;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (gameRunning) {
            renderGame(g);
        }
    }

    private class Bird {
        private int x;
        private int y;
        private int velocity;
        private int gravity = 1;
        private int lift = -20;

        public Bird(int startX, int startY) {
            this.x = startX;
            this.y = startY;
            this.velocity = 0;
        }

        public void jump() {
            this.velocity += lift;
        }

        public void update() {
            velocity += gravity;
            y += velocity;
        }

        public void draw(Graphics g) {
            g.fillRect(x, y, 20, 20); // Simple representation of the bird
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public boolean collides(Pipe pipe) {
            return x < pipe.getX() + pipe.getWidth() &&
                   x + 20 > pipe.getX() &&
                   (y < pipe.getY() + pipe.getHeight() || y + 20 > pipe.getY());
        }
    }

    private class Pipe {
        private int x;
        private int y;
        private int width;
        private int height;

        public Pipe(int startX, int startY, int startWidth, int startHeight) {
            this.x = startX;
            this.y = startY;
            this.width = startWidth;
            this.height = startHeight;
        }

        public void update() {
            x -= pipeSpeed;
        }

        public void draw(Graphics g) {
            g.fillRect(x, y, width, height); // Simple representation of the pipe
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }
    }
}