"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """Initialize the brick with position and dimensions.
        
        Args:
            x: X coordinate of the brick.
            y: Y coordinate of the brick.
            width: Width of the brick.
            height: Height of the brick.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.exists = True

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.exists = False

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the brick.
        
        Returns:
            A tuple containing (x, y, width, height) representing the brick's bounds.
        """
        return (self.x, self.y, self.width, self.height)