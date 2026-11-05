"""Brick entity for the Brick Breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float, color: Tuple[int, int, int]) -> None:
        """Initialize the brick with position, dimensions, and color.

        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick
            height: Height of the brick
            color: RGB color tuple of the brick
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.destroyed = True