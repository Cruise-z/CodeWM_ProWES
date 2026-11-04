"""Paddle entity for the brick breaker game."""

from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 15.0, speed: float = 7.0):
        """Initialize the paddle with position, size, and speed.

        Args:
            x: Initial x-coordinate of the paddle center.
            y: Initial y-coordinate of the paddle center.
            width: Width of the paddle.
            height: Height of the paddle.
            speed: Speed of the paddle movement.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.x += direction * self.speed

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the paddle.

        Returns:
            A tuple containing (x, y) coordinates of the paddle center.
        """
        return (self.x, self.y)

    def set_position(self, x: float, y: float) -> None:
        """Set the position of the paddle.

        Args:
            x: New x-coordinate of the paddle center.
            y: New y-coordinate of the paddle center.
        """
        self.x = x
        self.y = y

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the boundaries of the paddle.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates.
        """
        left = self.x - self.width / 2
        top = self.y - self.height / 2
        right = self.x + self.width / 2
        bottom = self.y + self.height / 2
        return (left, top, right, bottom)

    def get_width(self) -> float:
        """Get the width of the paddle.

        Returns:
            The width of the paddle.
        """
        return self.width

    def get_height(self) -> float:
        """Get the height of the paddle.

        Returns:
            The height of the paddle.
        """
        return self.height