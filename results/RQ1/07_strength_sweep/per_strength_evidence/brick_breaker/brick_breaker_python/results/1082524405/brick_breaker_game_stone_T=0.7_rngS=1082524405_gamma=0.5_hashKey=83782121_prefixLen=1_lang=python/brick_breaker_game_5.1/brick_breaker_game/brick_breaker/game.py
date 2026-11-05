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
        
        # Simulate a few iterations of gameplay
        for _ in range(100):  # Limit iterations for demo purposes
            if not self.running:
                break
            
            # Move the ball
            self.ball.move()
            
            # Check collisions with paddle
            if check_collision(self.ball, self.paddle):
                self.ball.bounce('vertical')
            
            # Check collisions with bricks
            for brick in self.bricks[:]:  # Iterate over a copy to allow removal
                if check_collision(self.ball, brick):
                    brick.destroy()
                    self.score.update(10)
                    self.ball.bounce('vertical')
                    # Remove destroyed brick from list
                    self.bricks.remove(brick)
            
            # Check if all bricks are destroyed
            if not self.bricks:
                return "win"
            
            # Check if ball falls below paddle (lose condition)
            if self.ball.y > 600:  # Assuming screen height is 600
                return "lose"
        
        # Default return if game doesn't end normally
        return "lose"

    def get_game_state(self) -> dict:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing the current game state information
        """
        return {
            "ball_position": (self.ball.x, self.ball.y),
            "paddle_position": (self.paddle.x, self.paddle.y),
            "brick_count": len(self.bricks),
            "score": self.score.get_value(),
            "is_running": self.running
        }