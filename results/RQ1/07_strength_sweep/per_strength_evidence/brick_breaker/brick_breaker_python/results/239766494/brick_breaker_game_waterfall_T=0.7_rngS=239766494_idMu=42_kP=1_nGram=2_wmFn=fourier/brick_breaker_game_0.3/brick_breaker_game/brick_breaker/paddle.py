"""Paddle entity for the brick breaker game."""

from typing import Final


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 10.0) -> None:
        """Initialize the paddle with position and dimensions.

        Args:
            x: Initial x-coordinate of the paddle.
            y: Initial y-coordinate of the paddle.
            width: Width of the paddle (default: 100.0).
            height: Height of the paddle (default: 10.0).
        """
        self.x: Final[float] = x
        self.y: Final[float] = y
        self.width: Final[float] = width
        self.height: Final[float] = height
        self.speed: float = 8.0

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.x += direction * self.speed

    def get_position(self) -> tuple[float, float]:
        """Get the current position of the paddle.

        Returns:
            A tuple containing (x, y) coordinates of the top-left corner.
        """
        return (self.x, self.y)

    def get_dimensions(self) -> tuple[float, float]:
        """Get the dimensions of the paddle.

        Returns:
            A tuple containing (width, height).
        """
        return (self.width, self.height)