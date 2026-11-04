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
        self.dx = 5.0  # Horizontal velocity
        self.dy = -5.0  # Vertical velocity

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates by adding
        the respective velocity values (dx and dy).
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on collision.

        Args:
            direction: Direction of bounce ('horizontal', 'vertical', or 'both')
        """
        if direction == 'horizontal':
            self.dx = -self.dx
        elif direction == 'vertical':
            self.dy = -self.dy
        elif direction == 'both':
            self.dx = -self.dx
            self.dy = -self.dy