"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which represents the ball in the game,
including its position, velocity, and movement behavior.
"""

from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10) -> None:
        """
        Initialize a new Ball instance.

        Args:
            x: The initial x-coordinate of the ball.
            y: The initial y-coordinate of the ball.
            radius: The radius of the ball (default: 10).
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.velocity_x = 0.0
        self.velocity_y = 0.0

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Reverse the ball's velocity in the specified directions.

        Args:
            horizontal: If True, reverse the horizontal velocity.
            vertical: If True, reverse the vertical velocity.
        """
        if horizontal:
            self.velocity_x = -self.velocity_x
        if vertical:
            self.velocity_y = -self.velocity_y