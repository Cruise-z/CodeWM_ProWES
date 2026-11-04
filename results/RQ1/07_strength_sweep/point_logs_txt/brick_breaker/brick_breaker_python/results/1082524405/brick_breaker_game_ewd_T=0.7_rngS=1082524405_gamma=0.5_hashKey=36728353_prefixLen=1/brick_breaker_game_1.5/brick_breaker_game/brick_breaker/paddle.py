"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which represents the paddle in the game.
The paddle handles its movement and boundary constraints.
"""

from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 20.0) -> None:
        """
        Initialize the paddle.

        Args:
            x: Initial x coordinate of the paddle
            y: Initial y coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8.0  # Movement speed

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: -1 to move left, 1 to move right, 0 to stay still
        """
        self.x += direction * self.speed

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the paddle.

        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )