"""
Paddle implementation for the Brick Breaker game.

This module defines the Paddle class responsible for managing the paddle's
position, movement, and boundary constraints within the game.
"""

from typing import Literal


class Paddle:
    """Represents a paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 10.0) -> None:
        """
        Initialize a new Paddle instance.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 10.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8.0

    def move(self, direction: Literal["left", "right"]) -> None:
        """
        Move the paddle horizontally within game boundaries.

        Args:
            direction: Movement direction ('left' or 'right')
        """
        if direction == "left":
            self.x -= self.speed
        elif direction == "right":
            self.x += self.speed

    def get_bounds(self) -> tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.

        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)