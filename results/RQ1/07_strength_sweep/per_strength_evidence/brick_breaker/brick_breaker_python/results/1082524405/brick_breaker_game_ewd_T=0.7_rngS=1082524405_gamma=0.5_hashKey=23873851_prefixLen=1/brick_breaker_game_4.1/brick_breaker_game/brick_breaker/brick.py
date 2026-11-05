"""Brick entity for the Brick Breaker game."""

from typing import Tuple

Vector2D = Tuple[int, int]


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, position: Vector2D = (0, 0), width: int = 75, height: int = 20, health: int = 1):
        """Initialize the brick with a position, dimensions, and health.

        Args:
            position: Position of the brick (x, y).
            width: Width of the brick.
            height: Height of the brick.
            health: Health points of the brick (determines how many hits it takes to break).
        """
        self._position = position
        self._width = width
        self._height = height
        self._health = health
        self._is_destroyed = False

    @property
    def position(self) -> Vector2D:
        """Get the current position of the brick."""
        return self._position

    @position.setter
    def position(self, value: Vector2D) -> None:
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
    def health(self) -> int:
        """Get the current health of the brick."""
        return self._health

    @property
    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed."""
        return self._is_destroyed

    def destroy(self) -> None:
        """Destroy the brick by reducing its health and marking it as destroyed if health reaches zero."""
        self._health -= 1
        if self._health <= 0:
            self._is_destroyed = True