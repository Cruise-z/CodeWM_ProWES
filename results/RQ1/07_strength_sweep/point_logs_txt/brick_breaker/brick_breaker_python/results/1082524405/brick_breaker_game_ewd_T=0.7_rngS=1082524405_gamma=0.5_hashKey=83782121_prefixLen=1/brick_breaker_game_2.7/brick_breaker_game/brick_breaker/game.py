"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's lifecycle, managing the main game loop,
handling events, updating game state, and rendering the game elements.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, resolve_collision
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker gameplay."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default is 800)
            screen_height: Height of the game screen (default is 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50,
            width=100.0,
            height=15.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Game state
        self.score = Score()
        self.lives = 3
        self.running = True

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height)
                self.bricks.append(brick)

    def handle_events(self) -> None:
        """Handle user input and system events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def update(self) -> None:
        """Update game state including ball movement and collision detection."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        # Ball with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Ball with paddle
        if check_collision(self.ball, self.paddle):
            resolve_collision(self.ball, self.paddle)
        
        # Ball with bricks
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                resolve_collision(self.ball, brick)
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update()
                self.score.increment_bricks_destroyed()
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
        
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
            else:
                # Reset ball position
                self.ball.x = self.screen_width // 2
                self.ball.y = self.screen_height // 2
                self.ball.speed_x = 5.0
                self.ball.speed_y = -5.0

    def draw(self) -> None:
        """Draw all game objects to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (brick.x, brick.y, brick.width, brick.height)
                )
        
        # Draw score and lives
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (self.screen_width - 120, 10))
        
        # Update the display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game loop, handling events, updating game state,
        and rendering the game until the game ends.
        """
        while self.running:
            self.handle_events()
            self.update()
            self.draw()
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()