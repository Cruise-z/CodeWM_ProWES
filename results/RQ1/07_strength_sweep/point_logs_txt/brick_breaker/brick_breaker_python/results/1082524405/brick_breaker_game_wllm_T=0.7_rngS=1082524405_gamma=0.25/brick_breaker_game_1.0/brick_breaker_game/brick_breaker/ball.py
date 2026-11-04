"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which represents the ball in the game.
The ball moves around the screen and bounces off surfaces.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball has a position, velocity, and size. It moves according to its
    velocity and can bounce off walls, the paddle, and bricks.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            radius: Radius of the ball (default: 10.0)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.velocity_x = 0.0
        self.velocity_y = 0.0

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates by adding the
        respective velocity values.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Reverse the ball's velocity in specified directions.
        
        Args:
            horizontal: If True, reverse the horizontal velocity (x-axis)
            vertical: If True, reverse the vertical velocity (y-axis)
        """
        if horizontal:
            self.velocity_x = -self.velocity_x
        if vertical:
            self.velocity_y = -self.velocity_y