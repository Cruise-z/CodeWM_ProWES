"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state.
"""

from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game.
    
    This class manages the game loop, updates game entities,
    handles collisions, and tracks the game state.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800.0)
            screen_height: Height of the game screen (default: 600.0)
        """
        self.screen_width: float = screen_width
        self.screen_height: float = screen_height
        
        # Initialize game entities
        self.ball: Ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle: Paddle = Paddle(screen_width / 2, screen_height - 50)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (8 * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score: Score = Score()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, updating positions,
        checking collisions, and handling game events until the game ends.
        """
        # Simple game loop - in a real implementation this would use pygame
        # and handle events, drawing, etc.
        game_over: bool = False
        
        while not game_over:
            # Update ball position
            self.ball.move()
            
            # Check wall collisions
            self._handle_wall_collisions()
            
            # Check paddle collision
            self._handle_paddle_collision()
            
            # Check brick collisions
            self._handle_brick_collisions()
            
            # Check win condition
            if self._check_win_condition():
                game_over = True
                
            # Check loss condition (simplified)
            if self.ball.y > self.screen_height:
                game_over = True

    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with game walls.
        
        Changes ball direction when it hits the left, right, or top walls.
        """
        # Left wall
        if self.ball.x - self.ball.radius <= 0:
            self.ball.bounce('horizontal')
            self.ball.x = self.ball.radius  # Prevent sticking
            
        # Right wall
        if self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
            self.ball.x = self.screen_width - self.ball.radius  # Prevent sticking
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            self.ball.y = self.ball.radius  # Prevent sticking

    def _handle_paddle_collision(self) -> None:
        """
        Handle collision between ball and paddle.
        
        Changes ball direction when it hits the paddle.
        """
        if (self.ball.y + self.ball.radius >= self.paddle.y and
            self.ball.y - self.ball.radius <= self.paddle.y + self.paddle.height and
            self.ball.x >= self.paddle.x and
            self.ball.x <= self.paddle.x + self.paddle.width):
            
            self.ball.bounce('vertical')
            # Add some angle based on where the ball hits the paddle
            relative_x = (self.ball.x - (self.paddle.x + self.paddle.width / 2)) / (self.paddle.width / 2)
            self.ball.dx = relative_x * 5.0

    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions between ball and bricks.
        
        Destroys bricks when hit by the ball and updates the score.
        """
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                self.score.update(10)
                self.ball.bounce('vertical')
                break  # Only handle one collision per frame

    def _check_win_condition(self) -> bool:
        """
        Check if all bricks have been destroyed.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        for brick in self.bricks:
            if not brick.destroyed:
                return False
        return True