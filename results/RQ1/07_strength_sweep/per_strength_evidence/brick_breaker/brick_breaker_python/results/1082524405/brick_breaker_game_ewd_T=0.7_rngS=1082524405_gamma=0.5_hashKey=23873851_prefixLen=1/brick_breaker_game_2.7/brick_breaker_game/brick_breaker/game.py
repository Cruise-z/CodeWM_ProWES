"""Game lifecycle orchestration for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    is_ball_off_screen,
    is_ball_out_of_bounds
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle, including initialization, updates, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen size.

        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.lives = 3
        self.running = True
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create a grid of bricks."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_rows = 5
        brick_cols = 10
        
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255)     # Blue
        ]
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick(
                    x=x,
                    y=y,
                    width=brick_width,
                    height=brick_height,
                    color=colors[row % len(colors)]
                )
                self.bricks.append(brick)

    def run(self) -> None:
        """Main game loop."""
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Cap the frame rate
            self.clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """Update game state."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        # Ball with paddle
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball with bricks
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                self.score.update(10)
        
        # Ball with walls
        if is_ball_out_of_bounds(self.ball, self.screen_width, self.screen_height):
            # Simple wall bounce logic
            if self.ball.rect.left < 0 or self.ball.rect.right > self.screen_width:
                self.ball.bounce('horizontal')
            if self.ball.rect.top < 0:
                self.ball.bounce('vertical')
        
        # Check if ball is off screen
        if is_ball_off_screen(self.ball, self.screen_height):
            self.lives -= 1
            # Reset ball position
            self.ball = Ball(
                x=self.screen_width // 2,
                y=self.screen_height // 2
            )
            
            # Check game over condition
            if self.lives <= 0:
                self.running = False

    def _render(self) -> None:
        """Render all game objects."""
        # Fill background
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw score and lives
        font = pygame.font.SysFont(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()