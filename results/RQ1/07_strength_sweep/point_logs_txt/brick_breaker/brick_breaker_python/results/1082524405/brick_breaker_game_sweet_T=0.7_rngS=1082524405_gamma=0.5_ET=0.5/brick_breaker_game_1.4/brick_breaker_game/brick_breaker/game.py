"""
Game lifecycle orchestration for the Brick Breaker game.

This module defines the main Game class that orchestrates the game's
lifecycle, including initialization, main loop execution, and game state management.
"""

import pygame
from typing import List, Optional

from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle, bricks,
    score, and the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        # Initialize Pygame
        pygame.init()
        
        # Setup screen
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Setup clock for consistent frame rate
        self.clock = pygame.time.Clock()
        
        # Game state
        self.running: bool = False
        
        # Initialize game entities
        self.ball: Ball = Ball(400, 300, 5, 5)
        self.paddle: Paddle = Paddle(360, 550, 80, 10)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score: Score = Score()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's main loop, including event processing,
        updating game state, and rendering the game screen.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self.clock.tick(60)

    def _update(self) -> None:
        """Update game state including ball movement and collision detection."""
        # Move the ball
        self.ball.move()
        
        # Ball collision with walls
        if self.ball.x <= 0 or self.ball.x >= self.screen_width - 10:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)
            
        # Ball collision with paddle
        if (self.ball.y + 10 >= self.paddle.y and 
            self.ball.x >= self.paddle.x and 
            self.ball.x <= self.paddle.x + self.paddle.width):
            self.ball.bounce(vertical=True)
        
        # Ball collision with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if brick.exists and check_collision(self.ball, brick):
                self.ball.bounce(vertical=True)
                brick.destroy()
                self.score.update(10)
                break  # Only collide with one brick per frame
        
        # Check if ball is out of bounds (lose condition)
        if self.ball.y > self.screen_height:
            self.running = False

    def _render(self) -> None:
        """Render the game screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.rect(self.screen, (255, 255, 255), 
                        (self.ball.x, self.ball.y, 10, 10))
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), 
                        (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height))
        
        # Draw bricks
        for brick in self.bricks:
            if brick.exists:
                pygame.draw.rect(self.screen, (255, 0, 0), 
                               (brick.x, brick.y, brick.width, brick.height))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_points()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()