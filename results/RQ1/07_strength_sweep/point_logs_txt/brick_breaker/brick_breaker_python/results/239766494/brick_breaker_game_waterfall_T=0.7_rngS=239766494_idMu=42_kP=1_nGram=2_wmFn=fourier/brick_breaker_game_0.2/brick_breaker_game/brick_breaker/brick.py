"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 50.0, height: float = 20.0):
        """Initialize the brick with position and dimensions.

        Args:
            x: X coordinate of the brick top-left corner
            y: Y coordinate of the brick top-left corner
            width: Width of the brick
            height: Height of the brick
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.is_destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.is_destroyed = True

    def get_position(self) -> Tuple[float, float]:
        """Get the position of the brick.

        Returns:
            A tuple containing (x, y) coordinates of the brick top-left corner
        """
        return (self.x, self.y)

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box coordinates of the brick.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def is_colliding(self, other) -> bool:
        """Check if this brick is colliding with another object.

        Args:
            other: Another object with get_bounds method

        Returns:
            True if colliding, False otherwise
        """
        left1, top1, right1, bottom1 = self.get_bounds()
        left2, top2, right2, bottom2 = other.get_bounds()

        return (
            left1 < right2 and
            right1 > left2 and
            top1 < bottom2 and
            bottom1 > top2
        )