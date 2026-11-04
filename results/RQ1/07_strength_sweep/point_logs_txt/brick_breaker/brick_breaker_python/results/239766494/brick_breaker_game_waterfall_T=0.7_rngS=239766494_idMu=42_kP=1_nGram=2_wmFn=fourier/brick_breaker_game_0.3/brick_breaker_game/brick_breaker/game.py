"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import Final

from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    check_brick_collision,
    handle_ball_brick_collision,
    handle_ball_paddle_collision
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle, including game objects and main loop."""

    def __init__(
        self,
        title: str,
        width: int,
        height: int,
        fps: int = 60
    ) -> None:
        """Initialize the game with window settings and create game objects.

        Args:
            title: Window title for the game.
            width: Width of the game window.
            height: Height of the game window.
            fps: Target frames per second for the game loop (default: 60).
        """
        # Store game configuration
        self.title: Final[str] = title
        self.width: Final[int] = width
        self.height: Final[int] = height
        self.fps: Final[int] = fps

        # Initialize Pygame
        pygame.init()

        # Create game window
        self.screen = pygame.display.set_mode((self.width, self.height))
        pygame.display.set_caption(self.title)

        # Create game objects
        self.ball = Ball(x=self.width // 2, y=self.height // 2)
        self.paddle = Paddle(
            x=(self.width - 100) // 2,
            y=self.height - 50
        )
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: list[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = 10
        rows = 5
        
        for row in range(rows):
            for col in range(bricks_per_row):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Create score tracker
        self.score = Score()
        self.score.set_max_bricks(len(self.bricks))
        
        # Game state
        self.running = False

    def run(self) -> None:
        """Run the main game loop."""
        self.running = True
        
        # Set up clock for FPS control
        clock = pygame.time.Clock()
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control frame rate
            clock.tick(self.fps)
        
        # Clean up
        pygame.quit()

    def _update(self) -> None:
        """Update game objects and handle collisions."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle (simple AI for demo purposes)
        self._ai_paddle_movement()
        
        # Handle collisions
        self._handle_collisions()
        
        # Check win condition
        if self.score.is_win():
            self.running = False

    def _ai_paddle_movement(self) -> None:
        """Simple AI to move the paddle towards the ball."""
        # Move paddle towards the ball's x position
        ball_x, _ = self.ball.get_position()
        paddle_x, _ = self.paddle.get_position()
        
        # Move paddle towards ball with some speed
        if ball_x > paddle_x + self.paddle.width / 2:
            self.paddle.move(1)  # Move right
        elif ball_x < paddle_x + self.paddle.width / 2:
            self.paddle.move(-1)  # Move left

    def _handle_collisions(self) -> None:
        """Check and handle all collisions in the game."""
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check collisions with bricks
        for brick in self.bricks:
            if check_brick_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.increment_destroyed()
                self.score.update()
                break  # Only handle first collision per frame

    def _render(self) -> None:
        """Render all game objects to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        ball_x, ball_y = self.ball.get_position()
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(ball_x), int(ball_y)),
            int(self.ball.get_radius())
        )
        
        # Draw paddle
        paddle_x, paddle_y = self.paddle.get_position()
        paddle_width, paddle_height = self.paddle.get_dimensions()
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (paddle_x, paddle_y, paddle_width, paddle_height)
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed:
                brick_x, brick_y = brick.get_position()
                brick_width, brick_height = brick.get_dimensions()
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (brick_x, brick_y, brick_width, brick_height)
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()