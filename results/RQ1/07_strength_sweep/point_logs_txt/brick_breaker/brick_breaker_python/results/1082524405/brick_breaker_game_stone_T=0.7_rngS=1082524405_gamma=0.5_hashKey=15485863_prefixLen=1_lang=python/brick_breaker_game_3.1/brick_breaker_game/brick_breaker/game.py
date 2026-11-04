"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class handles the game loop, initialization of game objects,
    and the coordination of game events.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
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
        
        # Game objects
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create the initial set of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = self.screen_width // (brick_width + brick_padding)
        rows = 5
        
        for row in range(rows):
            for col in range(bricks_per_row):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y)
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs until the game ends.
        """
        self.running = True
        
        # Main game loop
        clock = pygame.time.Clock()
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
            self.paddle.move(direction)
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle ball collisions
            # Wall collisions
            if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
                self.ball.bounce(horizontal=True)
            if self.ball.rect.top <= 0:
                self.ball.bounce(vertical=True)
            
            # Paddle collision
            if check_collision(self.ball, self.paddle):
                handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Brick collisions
            for brick in self.bricks[:]:  # Iterate over a copy to allow removal
                if not brick.destroyed and check_collision(self.ball, brick):
                    handle_ball_brick_collision(self.ball, brick)
                    self.score.update(points=10)
            
            # Check if ball falls below screen
            if self.ball.rect.top > self.screen_height:
                self.score.update(decrease_life=True)
                if self.score.is_game_over():
                    self.running = False
                else:
                    # Reset ball position
                    self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
            
            # Check win condition
            bricks_destroyed = sum(1 for brick in self.bricks if brick.destroyed)
            if self.score.is_win(bricks_destroyed, len(self.bricks)):
                self.running = False
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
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
                (255, 255, 255),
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
            lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            self.screen.blit(lives_text, (10, 50))
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # Cap at 60 FPS
        
        # Clean up
        pygame.quit()