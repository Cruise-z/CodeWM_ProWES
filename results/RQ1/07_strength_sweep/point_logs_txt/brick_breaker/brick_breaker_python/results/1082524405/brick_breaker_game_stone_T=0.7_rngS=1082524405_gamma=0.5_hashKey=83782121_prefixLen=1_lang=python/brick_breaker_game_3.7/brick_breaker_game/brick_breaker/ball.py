"""
Ball implementation for the Brick Breaker game.

This module defines the Ball class responsible for managing the ball's
position, movement, and bouncing behavior within the game.
"""

from typing import Tuple


class Ball:
    """Represents a ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: float = 10.0) -> None:
        """
        Initialize a new Ball instance.

        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            radius: Radius of the ball (default: 10.0)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.velocity_x = 5.0
        self.velocity_y = -5.0

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates by adding
        the respective velocity values to them.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction when it hits a surface.

        Args:
            direction: The surface hit - either 'horizontal' or 'vertical'
        """
        if direction == 'horizontal':
            self.velocity_x = -self.velocity_x
        elif direction == 'vertical':
            self.velocity_y = -self.velocity_y