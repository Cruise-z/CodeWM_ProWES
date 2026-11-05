"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's position,
velocity, and movement behavior including bouncing off surfaces.
"""

from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: float = 10.0) -> None:
        """
        Initialize a new Ball instance.

        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            radius: Radius of the ball (default: 10.0)
        """
        self.x: float = x
        self.y: float = y
        self.radius: float = radius
        self.vx: float = 0.0
        self.vy: float = 0.0

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.

        This method updates the ball's x and y coordinates by adding
        the respective velocity values to them.
        """
        self.x += self.vx
        self.y += self.vy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.

        Args:
            horizontal: If True, reverse the horizontal velocity (vx)
            vertical: If True, reverse the vertical velocity (vy)
        """
        if horizontal:
            self.vx = -self.vx
        if vertical:
            self.vy = -self.vy