"""
Game module for the Brick Breaker game.

This module defines the Game class which orchestrates the game lifecycle,
managing the ball, paddle, bricks, and score components.
"""

from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Represents the main game class for Brick Breaker.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score. It handles the game loop and interactions between game objects.
    """
    
    def __init__(self, ball_x: float = 400.0, ball_y: float = 300.0,
                 paddle_x: float = 350.0, paddle_y: float = 550.0,
                 brick_rows: int = 5, brick_cols: int = 10):
        """
        Initialize a new Game instance.
        
        Args:
            ball_x: Initial x-coordinate of the ball (default: 400.0)
            ball_y: Initial y-coordinate of the ball (default: 300.0)
            paddle_x: Initial x-coordinate of the paddle (default: 350.0)
            paddle_y: Initial y-coordinate of the paddle (default: 550.0)
            brick_rows: Number of rows of bricks (default: 5)
            brick_cols: Number of columns of bricks (default: 10)
        """
        # Initialize game components
        self.ball = Ball(ball_x, ball_y)
        self.paddle = Paddle(paddle_x, paddle_y)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create bricks
        self._create_bricks(brick_rows, brick_cols)
        
    def _create_bricks(self, rows: int, cols: int) -> None:
        """
        Create a grid of bricks for the game.
        
        Args:
            rows: Number of rows of bricks
            cols: Number of columns of bricks
        """
        brick_width = 50.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = 50.0
        start_y = 50.0
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the game flow, handling ball movement,
        collision detection, and updating game state.
        """
        # Simple game loop for demonstration purposes
        # In a real implementation, this would integrate with pygame
        pass
        
    def update(self) -> None:
        """
        Update the game state.
        
        This method handles moving the ball, checking collisions,
        and updating the score based on game events.
        """
        # Move the ball
        self.ball.move()
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
            
        # Check collision with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if brick.exists and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(10)
                break  # Only handle first collision per frame
                
        # Check boundaries
        # Right wall
        if self.ball.x + self.ball.radius > 800:
            self.ball.bounce('horizontal')
        # Left wall
        if self.ball.x - self.ball.radius < 0:
            self.ball.bounce('horizontal')
        # Top wall
        if self.ball.y - self.ball.radius < 0:
            self.ball.bounce('vertical')
            
        # Check if ball is out of bounds (bottom)
        # This would typically end the game in a full implementation