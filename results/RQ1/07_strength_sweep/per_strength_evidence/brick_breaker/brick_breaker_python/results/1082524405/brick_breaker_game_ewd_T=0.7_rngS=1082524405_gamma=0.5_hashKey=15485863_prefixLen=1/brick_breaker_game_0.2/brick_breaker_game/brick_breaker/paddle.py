"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.

    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: float, height: float, speed: float = 8.0):
        """
        Initialize a new Paddle instance.

        Args:
            x (float): Initial x-coordinate of the paddle's top-left corner.
            y (float): Initial y-coordinate of the paddle's top-left corner.
            width (float): Width of the paddle.
            height (float): Height of the paddle.
            speed (float): Speed at which the paddle moves. Defaults to 8.0.
        """
        self._x = x
        self._y = y
        self._width = width
        self._height = height
        self._speed = speed

    @property
    def x(self) -> float:
        """Get the x-coordinate of the paddle's top-left corner."""
        return self._x

    @property
    def y(self) -> float:
        """Get the y-coordinate of the paddle's top-left corner."""
        return self._y

    @property
    def width(self) -> float:
        """Get the width of the paddle."""
        return self._width

    @property
    def height(self) -> float:
        """Get the height of the paddle."""
        return self._height

    @property
    def speed(self) -> float:
        """Get the speed of the paddle."""
        return self._speed

    def move(self, direction: str, max_x: float) -> None:
        """
        Move the paddle horizontally within the game boundaries.

        Args:
            direction (str): The direction to move - 'left' or 'right'.
            max_x (float): The maximum x-coordinate allowed (right boundary).
        """
        if direction == 'left':
            self._x -= self._speed
        elif direction == 'right':
            self._x += self._speed
        else:
            raise ValueError("Direction must be 'left' or 'right'")

        # Ensure the paddle stays within the game boundaries
        if self._x < 0:
            self._x = 0
        if self._x + self._width > max_x:
            self._x = max_x - self._width

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the rectangle representation of the paddle.

        Returns:
            Tuple[float, float, float, float]: A tuple representing
            (x, y, width, height) of the paddle.
        """
        return (self._x, self._y, self._width, self._height)