"""Paddle entity for the brick breaker game."""

from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """Initialize the paddle with position and dimensions.
        
        Args:
            x: Initial x-coordinate of the paddle.
            y: Initial y-coordinate of the paddle.
            width: Width of the paddle.
            height: Height of the paddle.
        """
        self._x = x
        self._y = y
        self._width = width
        self._height = height
        self._speed = 8.0

    @property
    def x(self) -> float:
        """Get the x-coordinate of the paddle."""
        return self._x

    @property
    def y(self) -> float:
        """Get the y-coordinate of the paddle."""
        return self._y

    @property
    def width(self) -> float:
        """Get the width of the paddle."""
        return self._width

    @property
    def height(self) -> float:
        """Get the height of the paddle."""
        return self._height

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self._x += direction * self._speed

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the paddle.
        
        Returns:
            A tuple representing (left, top, right, bottom) coordinates.
        """
        left = self._x
        top = self._y
        right = self._x + self._width
        bottom = self._y + self._height
        return (left, top, right, bottom)