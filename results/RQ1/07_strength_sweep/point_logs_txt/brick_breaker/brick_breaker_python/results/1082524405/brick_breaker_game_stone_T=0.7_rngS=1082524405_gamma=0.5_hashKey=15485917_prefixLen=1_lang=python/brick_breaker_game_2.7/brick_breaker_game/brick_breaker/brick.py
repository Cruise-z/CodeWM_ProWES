"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float, hit_points: int = 1) -> None:
        """Initialize the brick with position, dimensions, and hit points.

        Args:
            x: The x-coordinate of the brick's top-left corner.
            y: The y-coordinate of the brick's top-left corner.
            width: The width of the brick.
            height: The height of the brick.
            hit_points: The number of hits required to destroy the brick.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.hit_points = hit_points
        self.alive = True

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.alive = False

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

    def take_hit(self) -> bool:
        """Reduce the brick's hit points and determine if it's destroyed.

        Returns:
            True if the brick was destroyed, False otherwise.
        """
        self.hit_points -= 1
        if self.hit_points <= 0:
            self.destroy()
            return True
        return False