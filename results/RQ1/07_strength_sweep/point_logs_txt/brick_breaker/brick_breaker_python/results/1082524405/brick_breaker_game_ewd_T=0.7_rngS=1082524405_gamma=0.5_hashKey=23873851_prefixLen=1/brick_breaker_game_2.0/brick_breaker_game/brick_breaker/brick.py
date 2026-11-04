"""Brick entity for the Brick Breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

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
        self.exists: bool = True

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.exists = False

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box coordinates of the brick.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates.
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )