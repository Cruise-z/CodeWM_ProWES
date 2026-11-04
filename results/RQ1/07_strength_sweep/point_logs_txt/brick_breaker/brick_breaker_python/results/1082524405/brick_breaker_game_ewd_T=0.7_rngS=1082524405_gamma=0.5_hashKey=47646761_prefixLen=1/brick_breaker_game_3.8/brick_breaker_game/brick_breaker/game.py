"""
Game module for the Brick Breaker game.

This module defines the Game class which orchestrates the game lifecycle,
managing the ball, paddle, bricks, and score.
"""

from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .score import Score
from .collision import detect_collision


class Game:
    """
    Represents the main game class for Brick Breaker.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score. It also handles the game loop and collision detection.
    """

    def __init__(self, ball_x: float = 400.0, ball_y: float = 300.0,
                 paddle_x: float = 350.0, paddle_y: float = 550.0,
                 brick_rows: int = 5, brick_cols: int = 10) -> None:
        """
        Initialize a new game instance.
        
        Args:
            ball_x: Initial x-coordinate of the ball (default: 400.0)
            ball_y: Initial y-coordinate of the ball (default: 300.0)
            paddle_x: Initial x-coordinate of the paddle (default: 350.0)
            paddle_y: Initial y-coordinate of the paddle (default: 550.0)
            brick_rows: Number of rows of bricks (default: 5)
            brick_cols: Number of columns of bricks (default: 10)
        """
        # Initialize game objects
        self.ball = Ball(ball_x, ball_y)
        self.paddle = Paddle(paddle_x, paddle_y)
        self.score = Score()
        
        # Create bricks
        self.bricks: List[Brick] = []
        brick_width = 80.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (800.0 - (brick_cols * (brick_width + brick_padding))) / 2.0
        start_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates the game state until the game ends.
        """
        # Simple game loop for demonstration purposes
        # In a real implementation, this would integrate with pygame
        for _ in range(100):  # Simulate 100 game ticks
            self._update_game_state()

    def _update_game_state(self) -> None:
        """
        Update the state of all game objects.
        
        This includes moving the ball, checking for collisions,
        and updating the score when bricks are destroyed.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle
        # For simplicity, we'll assume the paddle is moved elsewhere
        # In a full implementation, this would be handled by input processing
        
        # Constrain paddle to screen bounds
        self.paddle.constrain_to_bounds(0.0, 800.0 - self.paddle.width)
        
        # Check for collisions
        # Ball and paddle collision
        if detect_collision(self.ball, self.paddle):
            self.ball.bounce('y')  # Bounce vertically
            
        # Ball and brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to safely remove items
            if not brick.destroyed and detect_collision(self.ball, brick):
                brick.destroy()
                self.score.update(10)  # Add 10 points for each destroyed brick
                self.ball.bounce('y')  # Bounce vertically after hitting a brick
                
        # Ball and wall collisions
        # Right wall
        if self.ball.x >= 800.0 - self.ball.radius:
            self.ball.bounce('x')
        # Left wall
        if self.ball.x <= self.ball.radius:
            self.ball.bounce('x')
        # Top wall
        if self.ball.y <= self.ball.radius:
            self.ball.bounce('y')
        # Bottom wall (game over condition)
        if self.ball.y >= 600.0 - self.ball.radius:
            # Game over logic would go here
            pass