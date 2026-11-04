"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking within the game.
"""

from typing import Tuple


class Ball:
    """Represents a ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, dx: float = 2.0, dy: float = -2.0) -> None:
        """
        Initialize a new Ball instance.

        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            dx: Horizontal velocity of the ball (default: 2.0)
            dy: Vertical velocity of the ball (default: -2.0)
        """
        self.x: float = x
        self.y: float = y
        self.dx: float = dx
        self.dy: float = dy
        self.radius: float = 10.0

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, paddle_or_brick) -> None:
        """
        Handle bouncing behavior when the ball collides with a paddle or brick.

        Args:
            paddle_or_brick: The object the ball collided with (paddle or brick)
        """
        # Reverse vertical direction for bounce
        self.dy = -self.dy