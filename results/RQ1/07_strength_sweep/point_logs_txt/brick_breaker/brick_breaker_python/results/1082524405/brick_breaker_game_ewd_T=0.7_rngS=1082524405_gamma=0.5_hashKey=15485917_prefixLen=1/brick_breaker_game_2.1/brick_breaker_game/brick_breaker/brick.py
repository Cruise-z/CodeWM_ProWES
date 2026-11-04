"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """Initialize the brick with position and dimensions.

        Args:
            x: The x-coordinate of the brick's top-left corner.
            y: The y-coordinate of the brick's top-left corner.
            width: The width of the brick.
            height: The height of the brick.
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.is_alive: bool = True

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.is_alive = False