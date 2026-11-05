"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updates, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen size.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Initialize game components
        self.ball = Ball((screen_width // 2, screen_height // 2), (4, -4))
        self.paddle = Paddle((screen_width // 2 - 40, screen_height - 30))
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create bricks
        self._create_bricks()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
    def _create_bricks(self) -> None:
        """Create the brick layout."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 60
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick((x, y)))

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result message when the game ends.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle collisions
            handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Check brick collisions
            bricks_destroyed = 0
            for brick in self.bricks:
                if handle_ball_brick_collision(self.ball, brick):
                    self.score.update(10)
                    bricks_destroyed += 1
            
            # Check win condition
            if self.score.is_win(bricks_destroyed, len(self.bricks)):
                self.running = False
                return "You Win!"
                
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            self.ball.rect.draw(self.screen, (255, 255, 255))  # Draw ball
            self.paddle.rect.draw(self.screen, (255, 255, 255))  # Draw paddle
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(self.screen, brick.color, brick.rect)
            
            pygame.display.flip()
            self.clock.tick(60)
            
        return "Game Over"