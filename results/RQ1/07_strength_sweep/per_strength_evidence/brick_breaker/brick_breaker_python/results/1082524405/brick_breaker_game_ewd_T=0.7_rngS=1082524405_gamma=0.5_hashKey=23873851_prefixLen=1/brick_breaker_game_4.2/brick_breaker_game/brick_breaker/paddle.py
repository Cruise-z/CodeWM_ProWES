"""Paddle entity for the Brick Breaker game."""

from typing import Tuple

Vector2D = Tuple[int, int]


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, position: Vector2D = (350, 550), width: int = 100, height: int = 10):
        """Initialize the paddle with a position, width, and height.

        Args:
            position: Initial position of the paddle (x, y).
            width: Width of the paddle.
            height: Height of the paddle.
        """
        self._position = position
        self._width = width
        self._height = height
        self._speed = 5

    @property
    def position(self) -> Vector2D:
        """Get the current position of the paddle."""
        return self._position

    @position.setter
    def position(self, value: Vector2D) -> None:
        """Set the position of the paddle."""
        self._position = value

    @property
    def width(self) -> int:
        """Get the width of the paddle."""
        return self._width

    @property
    def height(self) -> int:
        """Get the height of the paddle."""
        return self._height

    @property
    def speed(self) -> int:
        """Get the movement speed of the paddle."""
        return self._speed

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement).
        """
        x, y = self._position
        x += direction * self._speed
        self._position = (x, y)

    def clamp_position(self, min_x: int, max_x: int) -> None:
        """Clamp the paddle's x-position within the specified bounds.

        Args:
            min_x: Minimum allowed x-coordinate.
            max_x: Maximum allowed x-coordinate.
        """
        x, y = self._position
        x = max(min_x, min(x, max_x))
        self._position = (x, y)