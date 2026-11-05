"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game.
"""

from typing import Tuple


class Paddle:
    """Represents a paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0) -> None:
        """
        Initialize a new Paddle instance.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 80.0)
            height: Height of the paddle (default: 10.0)
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.speed: float = 5.0

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )