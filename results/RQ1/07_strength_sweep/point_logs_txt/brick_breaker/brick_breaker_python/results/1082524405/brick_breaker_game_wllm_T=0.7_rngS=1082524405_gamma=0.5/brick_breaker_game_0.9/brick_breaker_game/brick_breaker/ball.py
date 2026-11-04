"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces.
    """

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
        the respective velocity values.
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse horizontal velocity
            vertical: If True, reverse vertical velocity
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy