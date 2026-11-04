"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 75.0, height: float = 20.0, points: int = 10):
        """Initialize the brick with position, dimensions, and score value.

        Args:
            x: X coordinate of the brick's center
            y: Y coordinate of the brick's center
            width: Width of the brick (default: 75.0)
            height: Height of the brick (default: 20.0)
            points: Points awarded for destroying this brick (default: 10)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.points = points
        self.visible = True

    def destroy(self) -> int:
        """Mark the brick as destroyed and return the points it awards.

        Returns:
            The number of points awarded for destroying this brick
        """
        self.visible = False
        return self.points

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the brick.

        Returns:
            A tuple containing (x, y) coordinates of the brick center
        """
        return (self.x, self.y)

    def get_bounding_box(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the brick.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        left = self.x - self.width / 2
        top = self.y - self.height / 2
        right = self.x + self.width / 2
        bottom = self.y + self.height / 2
        return (left, top, right, bottom)

    def is_visible(self) -> bool:
        """Check if the brick is currently visible.

        Returns:
            True if the brick is visible, False otherwise
        """
        return self.visible