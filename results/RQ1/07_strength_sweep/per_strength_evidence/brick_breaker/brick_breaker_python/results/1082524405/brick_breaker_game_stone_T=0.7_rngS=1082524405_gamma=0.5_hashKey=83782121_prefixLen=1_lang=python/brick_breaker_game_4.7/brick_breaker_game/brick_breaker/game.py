"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score while handling the main game loop and collision detection.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """Manages the overall game state and lifecycle."""

    def __init__(self) -> None:
        """
        Initialize a new Game instance.
        
        Sets up the game components including ball, paddle, bricks, and score.
        """
        # Initialize game objects
        self.ball = Ball(400.0, 300.0)
        self.paddle = Paddle(350.0, 550.0)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 50.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = 50.0
        start_y = 50.0
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = True

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("win" or "lose")
        """
        # Simple game loop for demonstration
        # In a real implementation, this would involve pygame event handling
        # and rendering, but for this exercise we focus on core logic
        
        # Simulate a few game steps
        for _ in range(100):  # Limit iterations for demo
            if not self.running:
                break
            
            # Move ball
            self.ball.move()
            
            # Check collisions
            self._handle_collisions()
            
            # Check win condition
            if not any(brick.alive for brick in self.bricks):
                return "win"
            
            # Check lose condition (ball falls below paddle)
            if self.ball.y > 600:  # Screen height is assumed to be 600
                return "lose"
        
        return "lose"

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        This method checks for collisions between the ball and other game objects
        and responds accordingly by updating positions, destroying bricks, and
        updating the score.
        """
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
        
        # Check collision with bricks
        for brick in self.bricks:
            if brick.alive and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(10)
                break  # Only process first collision per frame for simplicity
        
        # Check wall collisions (left/right)
        if self.ball.x <= 0 or self.ball.x >= 800:  # Screen width assumed to be 800
            self.ball.bounce('horizontal')
        
        # Check ceiling collision
        if self.ball.y <= 0:
            self.ball.bounce('vertical')