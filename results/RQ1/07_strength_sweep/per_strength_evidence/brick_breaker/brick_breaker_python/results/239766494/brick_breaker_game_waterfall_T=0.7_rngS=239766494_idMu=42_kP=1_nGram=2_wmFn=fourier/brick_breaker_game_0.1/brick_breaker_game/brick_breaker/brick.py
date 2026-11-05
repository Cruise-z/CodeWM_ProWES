"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 75.0, height: float = 20.0, points: int = 10):
        """Initialize the brick with position, size, and score value.

        Args:
            x: X-coordinate of the brick's top-left corner.
            y: Y-coordinate of the brick's top-left corner.
            width: Width of the brick.
            height: Height of the brick.
            points: Points awarded when the brick is destroyed.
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
            True if the brick was successfully destroyed, False if already destroyed.
        """
        if not self.destroyed:
            self.destroyed = True
            return True
        return False

    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed.

        Returns:
            True if the brick is destroyed, False otherwise.
        """
        return self.destroyed

    def get_position(self) -> Tuple[float, float]:
        """Get the position of the brick.

        Returns:
            A tuple containing (x, y) coordinates of the brick's top-left corner.
        """
        return (self.x, self.y)

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the boundaries of the brick.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates.
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def get_width(self) -> float:
        """Get the width of the brick.

        Returns:
            The width of the brick.
        """
        return self.width

    def get_height(self) -> float:
        """Get the height of the brick.

        Returns:
            The height of the brick.
        """
        return self.height

    def get_points(self) -> int:
        """Get the points awarded for destroying this brick.

        Returns:
            The points value of the brick.
        """
        return self.points