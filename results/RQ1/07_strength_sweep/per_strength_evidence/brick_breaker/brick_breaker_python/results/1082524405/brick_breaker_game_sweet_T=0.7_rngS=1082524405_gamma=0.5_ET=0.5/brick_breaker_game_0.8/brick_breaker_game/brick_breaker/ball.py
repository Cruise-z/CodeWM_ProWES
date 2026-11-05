"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which represents the ball in the game,
including its position, velocity, and movement behavior.
"""

from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: float = 10.0) -> None:
        """
        Initialize a new Ball instance.

        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            radius: Radius of the ball (default: 10.0)
        """
        self.x: float = x
        self.y: float = y
        self.radius: float = radius
        self.dx: float = 5.0  # Horizontal velocity
        self.dy: float = -5.0  # Vertical velocity

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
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
            self.dx *= -1
        if vertical:
            self.dy *= -1

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the ball.

        Returns:
            A tuple containing (x, y) coordinates
        """
        return (self.x, self.y)

    def set_position(self, x: float, y: float) -> None:
        """
        Set the position of the ball.

        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y