"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and game state management."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Game state
        self.score = Score()
        self.lives = 3
        self.running = True
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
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

    def run(self) -> None:
        """Main game loop."""
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle collisions
            # Ball and paddle
            handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Ball and bricks
            bricks_destroyed = 0
            for brick in self.bricks:
                if handle_ball_brick_collision(self.ball, brick):
                    self.score.update(10)
                    bricks_destroyed += 1
            
            # Check win condition
            if self.score.is_win(bricks_destroyed, len(self.bricks)):
                print("Congratulations! You won!")
                self.running = False
            
            # Check lose condition
            if self.ball.rect.top > self.screen_height:
                self.lives -= 1
                if self.lives <= 0:
                    print("Game Over! You lost.")
                    self.running = False
                else:
                    # Reset ball position
                    self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
            pygame.draw.circle(self.screen, (255, 255, 255), 
                              (self.ball.rect.centerx, self.ball.rect.centery), 
                              self.ball.radius)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(self.screen, brick.color, brick.rect)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()