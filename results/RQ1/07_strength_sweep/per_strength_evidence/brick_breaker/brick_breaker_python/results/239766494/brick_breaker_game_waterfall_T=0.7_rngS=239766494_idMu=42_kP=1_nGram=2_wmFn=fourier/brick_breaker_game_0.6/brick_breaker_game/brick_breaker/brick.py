"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """Initialize the brick with position and dimensions.
        
        Args:
            x: Initial x-coordinate of the brick.
            y: Initial y-coordinate of the brick.
            width: Width of the brick.
            height: Height of the brick.
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.is_destroyed: bool = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.is_destroyed = True

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box coordinates of the brick.
        
        Returns:
            A tuple containing (left, top, right, bottom) coordinates.
        """
        left: float = self.x
        top: float = self.y
        right: float = self.x + self.width
        bottom: float = self.y + self.height
        return (left, top, right, bottom)