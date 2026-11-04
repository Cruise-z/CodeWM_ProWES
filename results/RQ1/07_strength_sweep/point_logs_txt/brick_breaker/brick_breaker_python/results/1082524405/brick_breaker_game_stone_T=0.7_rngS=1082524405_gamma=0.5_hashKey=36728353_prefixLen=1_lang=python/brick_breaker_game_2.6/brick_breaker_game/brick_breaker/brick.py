"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 75.0, height: float = 20.0, points: int = 10):
        """Initialize the brick with position, dimensions, and score value.

        Args:
            x: Initial x coordinate of the brick's top-left corner
            y: Initial y coordinate of the brick's top-left corner
            width: Width of the brick (default: 75.0)
            height: Height of the brick (default: 20.0)
            points: Points awarded when brick is destroyed (default: 10)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.points = points
        self.destroyed = False

    def destroy(self) -> bool:
        """Mark the brick as destroyed.

        Returns:
            bool: True if the brick was successfully destroyed, False if already destroyed
        """
        if not self.destroyed:
            self.destroyed = True
            return True
        return False

    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed.

        Returns:
            bool: True if the brick is destroyed, False otherwise
        """
        return self.destroyed

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the brick.

        Returns:
            Tuple of (x, y) coordinates representing the brick's top-left corner
        """
        return (self.x, self.y)

    def get_bounding_box(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the brick.

        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def get_points(self) -> int:
        """Get the points awarded for destroying this brick.

        Returns:
            int: Points awarded for destroying this brick
        """
        return self.points