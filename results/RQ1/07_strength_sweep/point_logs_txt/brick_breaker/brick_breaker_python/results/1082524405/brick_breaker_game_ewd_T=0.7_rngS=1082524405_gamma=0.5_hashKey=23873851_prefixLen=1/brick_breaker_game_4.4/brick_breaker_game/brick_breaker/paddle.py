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
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        x, y = self._position
        new_x = x + direction * self._speed
        
        # Keep paddle within screen bounds (assume screen width is 800)
        if new_x < 0:
            new_x = 0
        elif new_x > 800 - self._width:
            new_x = 800 - self._width
            
        self._position = (new_x, y)