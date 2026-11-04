"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which represents the ball in the game.
It handles the ball's position, movement, and bouncing behavior.
"""

from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10) -> None:
        """
        Initialize the ball.

        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            radius: Radius of the ball (default: 10)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.dx = 0.0  # Velocity in x direction
        self.dy = 0.0  # Velocity in y direction

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, paddle_or_brick) -> None:
        """
        Handle bouncing off a paddle or brick.

        Args:
            paddle_or_brick: The object the ball bounced off (paddle or brick)
        """
        # Simple vertical bounce
        self.dy = -self.dy