"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete game experience.
"""

from typing import List, Tuple
import pygame
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_paddle_collision
from .score import Score


class Game:
    """
    Orchestrates the main game loop and game state management.
    
    This class handles the coordination between game entities and manages
    the overall game flow including initialization, updating game state,
    and determining game outcomes.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Setup bricks
        self._setup_bricks()
        
        # Set initial ball velocity
        self.ball.velocity_x = 3.0
        self.ball.velocity_y = -3.0

    def _setup_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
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
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, handles events, updates game state,
        and renders the game until the game ends.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        running = True
        while running and not self.score.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-5, 0)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(5, 0)
            
            # Keep paddle within screen bounds
            if self.paddle.x < 0:
                self.paddle.x = 0
            if self.paddle.x + self.paddle.width > self.screen_width:
                self.paddle.x = self.screen_width - self.paddle.width
            
            # Update ball position
            self.ball.move()
            
            # Check wall collisions
            if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
                self.ball.bounce(horizontal=True)
            if self.ball.y - self.ball.radius <= 0:
                self.ball.bounce(vertical=True)
            
            # Check if ball falls below paddle (lose condition)
            if self.ball.y > self.screen_height:
                self.score.set_loss()
                break
            
            # Check paddle collision
            if check_paddle_collision(self.ball, self.paddle):
                self.ball.bounce(vertical=True)
            
            # Check brick collisions
            for brick in self.bricks[:]:  # Create a copy to avoid modification during iteration
                if check_collision(self.ball, brick):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    self.score.update(10)
                    break  # Only handle one collision per frame
            
            # Check win condition
            if all(not brick.exists for brick in self.bricks):
                self.score.set_win()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen, 
                (255, 255, 255), 
                (int(self.ball.x), int(self.ball.y)), 
                int(self.ball.radius)
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen, 
                (255, 255, 255), 
                (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
            )
            
            # Draw bricks
            for brick in self.bricks:
                if brick.exists:
                    pygame.draw.rect(
                        screen, 
                        (255, 0, 0), 
                        (brick.x, brick.y, brick.width, brick.height)
                    )
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()