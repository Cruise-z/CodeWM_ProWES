"""Paddle entity for the brick breaker game."""

from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0, speed: float = 7.0):
        """Initialize the paddle with position, dimensions, and speed.

        Args:
            x: Initial x coordinate of the paddle's top-left corner
            y: Initial y coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 80.0)
            height: Height of the paddle (default: 10.0)
            speed: Movement speed of the paddle (default: 7.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: -1 to move left, 1 to move right, 0 to stay still
        """
        self.x += self.speed * direction

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the paddle.

        Returns:
            Tuple of (x, y) coordinates representing the paddle's top-left corner
        """
        return (self.x, self.y)

    def get_bounding_box(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the paddle.

        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def set_position(self, x: float, y: float) -> None:
        """Set the position of the paddle.

        Args:
            x: New x coordinate of the paddle's top-left corner
            y: New y coordinate of the paddle's top-left corner
        """
        self.x = x
        self.y = y