"""Paddle entity for the brick breaker game."""

from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0, speed: float = 7.0):
        """Initialize the paddle with position, dimensions, and speed.

        Args:
            x: Initial x coordinate of the paddle center
            y: Initial y coordinate of the paddle center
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
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the paddle.

        Returns:
            A tuple containing (x, y) coordinates of the paddle center
        """
        return (self.x, self.y)

    def get_bounding_box(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the paddle.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        left = self.x - self.width / 2
        top = self.y - self.height / 2
        right = self.x + self.width / 2
        bottom = self.y + self.height / 2
        return (left, top, right, bottom)

    def set_bounds(self, min_x: float, max_x: float) -> None:
        """Set the horizontal bounds for the paddle movement.

        Args:
            min_x: Minimum x coordinate allowed
            max_x: Maximum x coordinate allowed
        """
        # Ensure paddle stays within horizontal bounds
        if self.x - self.width / 2 < min_x:
            self.x = min_x + self.width / 2
        elif self.x + self.width / 2 > max_x:
            self.x = max_x - self.width / 2