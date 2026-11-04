"""Game orchestration module for the brick breaker game."""

import pygame
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities.
    
    Attributes:
        ball (Ball): The game ball.
        paddle (Paddle): The player's paddle.
        bricks (list[Brick]): List of bricks in the game.
        score (Score): The game score tracker.
        screen_width (int): Width of the game screen.
        screen_height (int): Height of the game screen.
        running (bool): Flag indicating if the game is running.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen. Defaults to 800.
            screen_height (int): Height of the game screen. Defaults to 600.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.running = False
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks = []
        self.score = Score()
        
        # Setup bricks
        self._setup_bricks()

    def _setup_bricks(self) -> None:
        """Create and position the bricks for the game."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update()
            
            # Render the game
            self._render(screen)
            
            # Cap the frame rate
            clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """Update the game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Handle ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Handle ball collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Handle ball collision with bricks
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.is_alive and check_collision(self.ball, brick):
                self.ball.bounce(vertical=True)
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(10)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
        
        # Move paddle with keyboard input
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move_left()
        if keys[pygame.K_RIGHT]:
            self.paddle.move_right()
        
        # Keep paddle within screen bounds
        bounds = self.paddle.get_bounds()
        if bounds[0] < 0:
            self.paddle.set_position(self.paddle.width / 2, self.paddle.y)
        elif bounds[2] > self.screen_width:
            self.paddle.set_position(self.screen_width - self.paddle.width / 2, self.paddle.y)
        
        # Check for win condition
        if self.score.is_win(len([b for b in self.bricks if not b.is_alive]), len(self.bricks)):
            self.running = False

    def _render(self, screen) -> None:
        """Render the game state to the screen."""
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw the paddle
        paddle_bounds = self.paddle.get_bounds()
        pygame.draw.rect(
            screen,
            (255, 255, 255),
            (
                int(paddle_bounds[0]),
                int(paddle_bounds[1]),
                int(paddle_bounds[2] - paddle_bounds[0]),
                int(paddle_bounds[3] - paddle_bounds[1])
            )
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if brick.is_alive:
                brick_bounds = brick.get_bounds()
                pygame.draw.rect(
                    screen,
                    (255, 0, 0),
                    (
                        int(brick_bounds[0]),
                        int(brick_bounds[1]),
                        int(brick_bounds[2] - brick_bounds[0]),
                        int(brick_bounds[3] - brick_bounds[1])
                    )
                )
        
        # Update the display
        pygame.display.flip()