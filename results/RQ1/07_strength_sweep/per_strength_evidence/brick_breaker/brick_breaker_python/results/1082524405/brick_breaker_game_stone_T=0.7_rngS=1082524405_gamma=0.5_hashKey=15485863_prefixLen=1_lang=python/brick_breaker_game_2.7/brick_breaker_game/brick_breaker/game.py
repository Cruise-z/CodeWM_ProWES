"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Manages the overall game state and execution."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game components
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = False
        
        # Create initial bricks
        self._create_bricks()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = self.screen_width // (brick_width + brick_padding)
        brick_rows = 5
        
        for row in range(brick_rows):
            for col in range(bricks_per_row):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y)
                self.bricks.append(brick)

    def _handle_events(self) -> None:
        """Handle pygame events such as quitting and key presses."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_game_state(self) -> None:
        """Update the positions and states of all game objects."""
        # Move the ball
        self.ball.move()
        
        # Keep ball in bounds
        if self.ball.rect.left < 0 or self.ball.rect.right > self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top < 0:
            self.ball.bounce(vertical=True)
            
        # Keep ball from going below the screen (lose life)
        if self.ball.rect.bottom > self.screen_height:
            self.score.update(0, lives_lost=True)
            # Reset ball position
            self.ball.rect.x = self.screen_width // 2
            self.ball.rect.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
            
        # Move the paddle
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        self.paddle.move(direction)
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Check collisions
        # Ball with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Ball with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                
        # Remove destroyed bricks
        self.bricks = [brick for brick in self.bricks if not brick.destroyed]

    def _draw_objects(self) -> None:
        """Draw all game objects on the screen."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and runs until the player quits
        or loses all lives.
        """
        self.running = True
        clock = pygame.time.Clock()
        
        while self.running and not self.score.is_game_over():
            self._handle_events()
            self._update_game_state()
            self._draw_objects()
            clock.tick(60)
            
        # Game over
        pygame.quit()