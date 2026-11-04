"""
Game lifecycle orchestration for the Brick Breaker game.

This module contains the main Game class that orchestrates the game's
lifecycle, including initialization, main loop execution, and game state management.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle, bricks,
    collision detection, and scoring system.
    """

    def __init__(self, width: int = 800, height: int = 600) -> None:
        """
        Initialize the game with default dimensions.
        
        Args:
            width: Width of the game window
            height: Height of the game window
        """
        self.width: int = width
        self.height: int = height
        
        # Initialize game objects
        self.ball: Ball = Ball(400, 300, 5, 5)
        self.paddle: Paddle = Paddle(360, 550, 80, 10)
        self.bricks: List[Brick] = []
        self.score: Score = Score()
        
        # Create bricks
        self._create_bricks()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick properties
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Wall collisions
        if self.ball.x <= 0 or self.ball.x >= self.width - 10:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)
            
        # Paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.exists and check_brick_collision(self.ball, brick):
                self.ball.bounce(vertical=True)
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(1)
                
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            if brick in self.bricks:
                self.bricks.remove(brick)

    def _update_game_state(self) -> None:
        """Update the game state for the current frame."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            # In a real implementation, this would trigger a win state
            pass

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, runs the game loop, and handles
        the game lifecycle until the user quits.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.width, self.height))
        pygame.display.set_caption("Brick Breaker")
        
        # Set up the clock
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle paddle movement (simplified for this implementation)
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-5)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(5)
                
            # Update game state
            self._update_game_state()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.rect(screen, (255, 255, 255), 
                           (int(self.ball.x), int(self.ball.y), 10, 10))
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), 
                           (int(self.paddle.x), int(self.paddle.y), 
                            int(self.paddle.width), int(self.paddle.height)))
            
            # Draw bricks
            for brick in self.bricks:
                if brick.exists:
                    pygame.draw.rect(screen, (255, 0, 0), 
                                   (int(brick.x), int(brick.y), 
                                    int(brick.width), int(brick.height)))
            
            # Update display
            pygame.display.flip()
            
            # Cap the frame rate
            clock.tick(60)
            
        # Quit pygame
        pygame.quit()