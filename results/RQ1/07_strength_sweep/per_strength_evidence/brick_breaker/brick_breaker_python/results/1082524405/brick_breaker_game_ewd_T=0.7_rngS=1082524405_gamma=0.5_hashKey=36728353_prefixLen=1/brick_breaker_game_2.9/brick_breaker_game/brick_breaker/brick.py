"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """Initialize the brick with position, dimensions, and color.
        
        Args:
            x: Initial x-coordinate of the brick.
            y: Initial y-coordinate of the brick.
            width: Width of the brick.
            height: Height of the brick.
            color: RGB color tuple of the brick (default is red).
        """
        self._x = x
        self._y = y
        self._width = width
        self._height = height
        self._color = color
        self._is_destroyed = False

    @property
    def x(self) -> float:
        """Get the x-coordinate of the brick."""
        return self._x

    @property
    def y(self) -> float:
        """Get the y-coordinate of the brick."""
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
    def color(self) -> Tuple[int, int, int]:
        """Get the color of the brick."""
        return self._color

    @property
    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed."""
        return self._is_destroyed

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self._is_destroyed = True

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the brick.
        
        Returns:
            A tuple representing (left, top, right, bottom) coordinates.
        """
        left = self._x
        top = self._y
        right = self._x + self._width
        bottom = self._y + self._height
        return (left, top, right, bottom)