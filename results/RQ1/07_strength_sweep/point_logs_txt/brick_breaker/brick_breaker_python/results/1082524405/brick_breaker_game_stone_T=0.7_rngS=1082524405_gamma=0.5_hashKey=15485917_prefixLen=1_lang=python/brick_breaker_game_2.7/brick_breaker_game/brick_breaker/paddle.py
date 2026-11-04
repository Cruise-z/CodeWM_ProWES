"""Paddle entity for the brick breaker game."""

from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """Initialize the paddle with position and dimensions.

        Args:
            x: The initial x-coordinate of the paddle.
            y: The initial y-coordinate of the paddle.
            width: The width of the paddle.
            height: The height of the paddle.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: The direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.x += direction * self.speed

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box coordinates of the paddle.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates.
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )