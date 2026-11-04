"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking within the game.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """
    
    def __init__(self, x: float, y: float, radius: float = 10.0) -> None:
        """
        Initialize a new ball.
        
        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            radius: Radius of the ball (default: 10.0)
        """
        self.x: float = x
        self.y: float = y
        self.radius: float = radius
        
        # Movement velocity (pixels per frame)
        self.velocity_x: float = 3.0
        self.velocity_y: float = -3.0
    
    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method should be called every frame to animate the ball.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y
    
    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction upon collision.
        
        Args:
            direction: The axis along which to reverse velocity
                      ("horizontal" or "vertical")
        """
        if direction == "horizontal":
            self.velocity_x = -self.velocity_x
        elif direction == "vertical":
            self.velocity_y = -self.velocity_y