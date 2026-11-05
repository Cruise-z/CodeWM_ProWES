"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates the various game entities,
and handles the overall game state management.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, coordinates the movement of entities,
    handles collisions, and updates the score.
    """
    
    def __init__(self, 
                 ball_x: float = 400.0, 
                 ball_y: float = 300.0,
                 paddle_x: float = 350.0, 
                 paddle_y: float = 550.0,
                 brick_rows: int = 5,
                 brick_cols: int = 10):
        """
        Initialize the game with default or specified parameters.
        
        Args:
            ball_x: Initial x-coordinate of the ball
            ball_y: Initial y-coordinate of the ball
            paddle_x: Initial x-coordinate of the paddle
            paddle_y: Initial y-coordinate of the paddle
            brick_rows: Number of rows of bricks
            brick_cols: Number of columns of bricks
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
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (800 - (cols * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
    
    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        """
        # Ball and wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= 800:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Ball and paddle collision
        if self._check_paddle_collision():
            self.ball.bounce('vertical')
        
        # Ball and brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.exists and check_collision(self.ball, brick):
                self.ball.bounce('vertical')
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(10)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            if brick in self.bricks:
                self.bricks.remove(brick)
    
    def _check_paddle_collision(self) -> bool:
        """
        Check if the ball collides with the paddle.
        
        Returns:
            True if collision occurs, False otherwise
        """
        ball_left = self.ball.x - self.ball.radius
        ball_right = self.ball.x + self.ball.radius
        ball_top = self.ball.y - self.ball.radius
        ball_bottom = self.ball.y + self.ball.radius
        
        paddle_left, paddle_top, paddle_right, paddle_bottom = self.paddle.get_bounds()
        
        return (ball_left < paddle_right and
                ball_right > paddle_left and
                ball_top < paddle_bottom and
                ball_bottom > paddle_top)
    
    def _handle_input(self) -> None:
        """
        Handle player input for paddle movement.
        """
        # This would typically handle keyboard input in a real implementation
        # For now, we'll leave this as a placeholder
        pass
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the game flow including input handling,
        entity movement, collision detection, and rendering.
        """
        # In a full implementation, this would contain the pygame game loop
        # For this minimal implementation, we'll just simulate one frame
        
        # Handle input
        self._handle_input()
        
        # Move ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Move paddle
        # In a real implementation, this would respond to actual input
        # For now, we'll keep it as a placeholder
        pass