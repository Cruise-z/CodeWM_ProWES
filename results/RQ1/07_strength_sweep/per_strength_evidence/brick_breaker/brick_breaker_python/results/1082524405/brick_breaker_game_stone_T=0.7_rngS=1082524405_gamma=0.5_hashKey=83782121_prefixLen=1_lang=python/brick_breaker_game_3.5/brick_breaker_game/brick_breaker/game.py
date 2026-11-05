"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score while implementing the main game loop.
"""

from typing import List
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
        
        Sets up the game objects including ball, paddle, bricks, and score.
        """
        # Initialize game objects
        self.ball = Ball(400, 300)
        self.paddle = Paddle(350, 550)
        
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

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("win" or "lose")
        """
        # Simple game loop simulation
        # In a real implementation, this would contain pygame event handling
        # and rendering logic
        
        # For this exercise, we'll simulate a basic game flow
        # that demonstrates the core mechanics
        
        # Move the ball
        self.ball.move()
        
        # Check collisions with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
        
        # Check collisions with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if check_collision(self.ball, brick) and brick.alive:
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(10)
        
        # Check if all bricks are destroyed
        if all(not brick.alive for brick in self.bricks):
            return "win"
        
        # Check if ball falls below paddle (lose condition)
        if self.ball.y > 600:  # Assuming screen height is 600
            return "lose"
        
        # Move paddle (simple AI for demo)
        if self.ball.x < self.paddle.x + self.paddle.width / 2:
            self.paddle.move("left")
        else:
            self.paddle.move("right")
        
        return "running"