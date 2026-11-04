"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.

    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float, height: float, points: int = 10):
        """
        Initialize a new Brick instance.

        Args:
            x (float): X-coordinate of the brick's top-left corner.
            y (float): Y-coordinate of the brick's top-left corner.
            width (float): Width of the brick.
            height (float): Height of the brick.
            points (int): Points awarded when this brick is destroyed. Defaults to 10.
        """
        self._x = x
        self._y = y
        self._width = width
        self._height = height
        self._points = points
        self._is_destroyed = False

    @property
    def x(self) -> float:
        """Get the x-coordinate of the brick's top-left corner."""
        return self._x

    @property
    def y(self) -> float:
        """Get the y-coordinate of the brick's top-left corner."""
        return self._y

    @property
    def width(self) -> float:
        """Get the width of the brick."""
        return self._width

    @property
    def height(self) -> float:
        """Get the height of the brick."""
        return self._height

    @property
    def points(self) -> int:
        """Get the points awarded for destroying this brick."""
        return self._points

    @property
    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed."""
        return self._is_destroyed

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.

        Once destroyed, the brick cannot be destroyed again.
        """
        self._is_destroyed = True

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the rectangle representation of the brick.

        Returns:
            Tuple[float, float, float, float]: A tuple representing
            (x, y, width, height) of the brick.
        """
        return (self._x, self._y, self._width, self._height)