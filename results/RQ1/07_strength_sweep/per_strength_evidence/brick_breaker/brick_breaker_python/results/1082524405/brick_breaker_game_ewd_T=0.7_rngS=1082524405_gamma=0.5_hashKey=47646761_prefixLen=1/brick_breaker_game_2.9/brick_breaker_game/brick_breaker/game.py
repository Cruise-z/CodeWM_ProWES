"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the main game loop
and interactions between game entities.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score tracking. It also controls the main game loop and collision
    detection.
    """
    
    def __init__(self, 
                 ball_x: float = 400, 
                 ball_y: float = 300,
                 paddle_x: float = 350,
                 paddle_y: float = 550,
                 brick_rows: int = 5,
                 brick_cols: int = 10) -> None:
        """
        Initialize the game with default or specified parameters.
        
        Args:
            ball_x: Initial x-coordinate of the ball (default: 400)
            ball_y: Initial y-coordinate of the ball (default: 300)
            paddle_x: Initial x-coordinate of the paddle (default: 350)
            paddle_y: Initial y-coordinate of the paddle (default: 550)
            brick_rows: Number of rows of bricks (default: 5)
            brick_cols: Number of columns of bricks (default: 10)
        """
        # Initialize game entities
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
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = 50
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's core logic including:
        - Ball movement
        - Collision detection
        - Brick destruction
        - Score updating
        """
        # Simple game loop
        running = True
        while running:
            # Handle ball movement
            self.ball.move()
            
            # Check for collisions with walls (simple boundary check)
            # Note: Wall collision handling is omitted for brevity
            # In a full implementation, this would handle screen boundaries
            
            # Check for collisions with paddle
            if check_collision(self.ball, self.paddle):
                self.ball.bounce('vertical')
            
            # Check for collisions with bricks
            for brick in self.bricks[:]:  # Iterate over a copy to allow modification during iteration
                if check_collision(self.ball, brick) and brick.exists:
                    brick.destroy()
                    self.ball.bounce('vertical')
                    self.score.update(10)
                    break  # Only handle first collision per frame
            
            # Check for win condition (all bricks destroyed)
            if not any(brick.exists for brick in self.bricks):
                # Game won logic would go here
                pass
            
            # Check for lose condition (ball falls below paddle)
            # This is simplified - a real implementation would have more robust checks
            if self.ball.y > 600:  # Assuming screen height is around 600
                # Game lost logic would go here
                pass
            
            # Break condition for demo purposes
            # In a real implementation, this would be based on game state
            if self.ball.x > 800 or self.ball.x < 0:  # Simple exit condition
                break

    def get_game_state(self) -> dict:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing current game state information
        """
        return {
            'ball': {
                'x': self.ball.x,
                'y': self.ball.y,
                'radius': self.ball.radius
            },
            'paddle': {
                'x': self.paddle.x,
                'y': self.paddle.y,
                'width': self.paddle.width,
                'height': self.paddle.height
            },
            'bricks': [
                {
                    'x': brick.x,
                    'y': brick.y,
                    'width': brick.width,
                    'height': brick.height,
                    'exists': brick.exists
                } for brick in self.bricks
            ],
            'score': self.score.value
        }