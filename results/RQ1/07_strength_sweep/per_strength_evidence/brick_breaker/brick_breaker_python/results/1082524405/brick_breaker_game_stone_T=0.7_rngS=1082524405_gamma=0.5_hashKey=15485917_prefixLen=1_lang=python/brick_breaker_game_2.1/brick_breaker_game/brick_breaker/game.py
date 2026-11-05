"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class which orchestrates the game's
lifecycle, including initialization, main loop execution, and component
management.
"""

from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game state, including the ball, paddle,
    bricks, and score. It controls the game loop and handles
    interactions between game components.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0) -> None:
        """
        Initialize the game with default components.
        
        Args:
            screen_width: The width of the game screen (default: 800.0).
            screen_height: The height of the game screen (default: 600.0).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game components
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick layout parameters
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) / 2
        offset_y = 50.0
        
        # Create bricks in a grid pattern
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = offset_x + col * (brick_width + brick_padding)
                y = offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates the game state and handles
        interactions until the game ends.
        """
        # In a real implementation, this would contain the main game loop
        # with event handling, rendering, etc.
        # For this exercise, we'll just ensure the components are properly initialized
        pass

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles movement, collision detection, and game logic
        for a single frame update.
        """
        # Move the ball
        self.ball.move()
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Check for collisions with bricks
        for brick in self.bricks:
            if brick.alive and check_collision(self.ball, brick):
                brick.destroy()
                self.score.update(10)
                # Bounce the ball
                self.ball.bounce(horizontal=False, vertical=True)
                break  # Only handle one collision per frame
        
        # Check for collision with paddle
        if check_collision(self.ball, self.paddle):
            # Bounce the ball upward
            self.ball.bounce(horizontal=False, vertical=True)
        
        # Check for ball going below the screen (game over condition)
        if self.ball.y > self.screen_height:
            # Reset ball position
            self.ball.x = self.screen_width / 2
            self.ball.y = self.screen_height / 2
            self.ball.velocity_x = 3.0
            self.ball.velocity_y = -3.0
            
        # Check for win condition (all bricks destroyed)
        if all(not brick.alive for brick in self.bricks):
            # In a real game, this might trigger a win state
            pass