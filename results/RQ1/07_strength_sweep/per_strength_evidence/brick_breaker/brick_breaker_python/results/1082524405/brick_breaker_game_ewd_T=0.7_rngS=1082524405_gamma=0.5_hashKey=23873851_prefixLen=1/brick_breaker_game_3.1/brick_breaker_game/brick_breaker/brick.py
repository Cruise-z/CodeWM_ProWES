"""Brick entity for the Brick Breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 60, height: int = 20):
        """Initialize the brick with position and size.

        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 60)
            height: Height of the brick (default: 20)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.is_destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.is_destroyed = True

    def get_rect(self) -> Tuple[float, float, float, float]:
        """Get the bounding rectangle of the brick.

        Returns:
            Tuple of (x, y, width, height) representing the brick's rectangle
        """
        return (self.x, self.y, self.width, self.height)