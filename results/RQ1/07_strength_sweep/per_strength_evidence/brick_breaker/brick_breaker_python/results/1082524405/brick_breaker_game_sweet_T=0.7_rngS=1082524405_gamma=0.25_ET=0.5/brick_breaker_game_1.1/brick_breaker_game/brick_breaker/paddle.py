"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which represents the player-controlled
paddle in the game, including its position, size, and movement behavior.
"""

from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 100, height: int = 10) -> None:
        """
        Initialize a new Paddle instance.

        Args:
            x: The initial x-coordinate of the paddle.
            y: The initial y-coordinate of the paddle.
            width: The width of the paddle (default: 100).
            height: The height of the paddle (default: 10).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 5.0

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: The direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.x += direction * self.speed

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates.
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )