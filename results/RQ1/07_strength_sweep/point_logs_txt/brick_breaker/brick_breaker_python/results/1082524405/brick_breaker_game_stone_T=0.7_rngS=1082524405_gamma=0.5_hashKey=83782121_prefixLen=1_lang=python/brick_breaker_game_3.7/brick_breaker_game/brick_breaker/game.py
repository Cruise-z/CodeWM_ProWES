"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score while handling the main game loop.
"""

from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .score import Score
from .collision import check_collision


class Game:
    """Orchestrates the Brick Breaker game lifecycle."""

    def __init__(self) -> None:
        """Initialize the game with all required components."""
        # Initialize game objects
        self.ball = Ball(400, 300)
        self.paddle = Paddle(350, 550)
        
        # Create bricks - 10 rows, 8 columns
        self.bricks: List[Brick] = []
        brick_width = 50.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = 50.0
        start_y = 50.0
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game outcome ('win' or 'lose')
        """
        # Simple game loop - in a real implementation this would involve pygame
        # and handle events, rendering, etc.
        while True:
            # Move the ball
            self.ball.move()
            
            # Check collisions
            self._handle_collisions()
            
            # Check win condition
            if all(not brick.alive for brick in self.bricks):
                return "win"
            
            # Check lose condition (ball falls below paddle)
            if self.ball.y > 600:
                return "lose"
        
        return "unknown"

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball-paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
        
        # Ball-brick collisions
        for brick in self.bricks:
            if brick.alive and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(10)
        
        # Wall collisions (left/right)
        if self.ball.x <= 0 or self.ball.x >= 800:
            self.ball.bounce('horizontal')
        
        # Wall collision (top)
        if self.ball.y <= 0:
            self.ball.bounce('vertical')