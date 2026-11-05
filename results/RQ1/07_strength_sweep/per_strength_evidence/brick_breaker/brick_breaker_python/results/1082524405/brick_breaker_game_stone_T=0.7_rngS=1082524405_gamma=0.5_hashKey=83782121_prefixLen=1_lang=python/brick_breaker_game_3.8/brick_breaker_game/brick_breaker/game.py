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
    """Manages the overall game state and lifecycle."""

    def __init__(self) -> None:
        """Initialize the game with default entities and state."""
        # Initialize game objects
        self.ball = Ball(400, 300)
        self.paddle = Paddle(350, 550)
        
        # Create bricks - 10 rows, 10 columns
        self.bricks: List[Brick] = []
        for row in range(10):
            for col in range(10):
                brick = Brick(col * 60 + 30, row * 30 + 50)
                self.bricks.append(brick)
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("win" or "lose")
        """
        self.running = True
        
        # Simple game loop - in a real implementation this would be more complex
        # and handle pygame events, rendering, etc.
        while self.running:
            # Handle ball movement
            self.ball.move()
            
            # Check collisions
            self._handle_collisions()
            
            # Check win condition
            if all(not brick.alive for brick in self.bricks):
                self.running = False
                return "win"
            
            # Check lose condition (ball falls below paddle)
            if self.ball.y > 600:
                self.running = False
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
        
        # Ball-wall collisions (left/right)
        if self.ball.x <= 0 or self.ball.x >= 800:
            self.ball.bounce('horizontal')
        
        # Ball-wall collisions (top)
        if self.ball.y <= 0:
            self.ball.bounce('vertical')