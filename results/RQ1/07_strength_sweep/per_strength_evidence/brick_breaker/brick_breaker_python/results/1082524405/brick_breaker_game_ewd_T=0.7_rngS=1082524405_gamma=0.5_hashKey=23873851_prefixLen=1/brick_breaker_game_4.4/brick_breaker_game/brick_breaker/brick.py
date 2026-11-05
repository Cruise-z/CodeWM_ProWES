"""Brick entity for the Brick Breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, position: Tuple[int, int] = (0, 0), width: int = 75, height: int = 20):
        """Initialize the brick with a position, width, and height.

        Args:
            position: Position of the brick (x, y).
            width: Width of the brick.
            height: Height of the brick.
        """
        self._position = position
        self._width = width
        self._height = height
        self._is_destroyed = False

    @property
    def position(self) -> Tuple[int, int]:
        """Get the position of the brick."""
        return self._position

    @position.setter
    def position(self, value: Tuple[int, int]) -> None:
        """Set the position of the brick."""
        self._position = value

    @property
    def width(self) -> int:
        """Get the width of the brick."""
        return self._width

    @property
    def height(self) -> int:
        """Get the height of the brick."""
        return self._height

    @property
    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed."""
        return self._is_destroyed

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self._is_destroyed = True