"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """
    
    def __init__(self, x: float, y: float, radius: int = 10) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball center
            y: Initial y-coordinate of the ball center
            radius: Radius of the ball (default: 10)
        """
        self.x = x
        self.y = y
        self.radius = radius
        
        # Movement velocity (pixels per frame)
        self.velocity_x = 5.0
        self.velocity_y = -5.0
    
    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method modifies the ball's x and y coordinates.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y
    
    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction when it hits a surface.
        
        Args:
            direction: The direction of the bounce ('horizontal' or 'vertical')
        """
        if direction == 'horizontal':
            self.velocity_x = -self.velocity_x
        elif direction == 'vertical':
            self.velocity_y = -self.velocity_y