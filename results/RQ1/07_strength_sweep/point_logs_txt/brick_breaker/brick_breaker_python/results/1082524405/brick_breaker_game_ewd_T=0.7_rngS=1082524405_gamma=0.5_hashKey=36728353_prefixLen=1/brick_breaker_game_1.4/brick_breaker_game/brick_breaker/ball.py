"""
Ball entity for the brick breaker game.

This module defines the Ball class which represents the ball in the game.
The ball handles its movement and bouncing behavior.
"""

from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, radius: float = 10.0) -> None:
        """
        Initialize the ball.

        Args:
            x: Initial x coordinate of the ball center
            y: Initial y coordinate of the ball center
            radius: Radius of the ball
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.dx = 5.0  # Horizontal velocity
        self.dy = -5.0  # Vertical velocity

    def move(self) -> None:
        """
        Move the ball by its velocity.

        Updates the ball's position based on its current velocity.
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