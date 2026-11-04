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
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self.ball = Ball((screen_width // 2, screen_height // 2), (4, -4))
        self.paddle = Paddle((screen_width // 2 - 40, screen_height - 30))
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create bricks
        self._create_bricks()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create the brick layout."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + 50
                self.bricks.append(Brick((x, y)))

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: A message indicating the game result.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle input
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
            for brick in self.bricks:
                if handle_ball_brick_collision(self.ball, brick):
                    self.score.update(10)
            
            # Check win condition
            if self.score.is_win(self.bricks):
                self.running = False
                return "You Win!"
            
            # Check loss condition
            if self.score.is_loss(self.ball.position[1], self.screen_height):
                self.running = False
                return "Game Over!"
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (int(self.ball.position[0]), int(self.ball.position[1])),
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
            
            # Update display
            pygame.display.flip()
            
            # Control frame rate
            self.clock.tick(60)
            
        return "Game Finished"

    def __del__(self) -> None:
        """Clean up Pygame resources when the game object is destroyed."""
        pygame.quit()