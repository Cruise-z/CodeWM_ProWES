"""Brick entity for the brick breaker game."""

from typing import Final


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 75.0, height: float = 20.0) -> None:
        """Initialize the brick with position and dimensions.

        Args:
            x: Initial x-coordinate of the brick.
            y: Initial y-coordinate of the brick.
            width: Width of the brick (default: 75.0).
            height: Height of the brick (default: 20.0).
        """
        self.x: Final[float] = x
        self.y: Final[float] = y
        self.width: Final[float] = width
        self.height: Final[float] = height
        self.is_destroyed: bool = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.is_destroyed = True

    def get_position(self) -> tuple[float, float]:
        """Get the current position of the brick.

        Returns:
            A tuple containing (x, y) coordinates of the top-left corner.
        """
        return (self.x, self.y)

    def get_dimensions(self) -> tuple[float, float]:
        """Get the dimensions of the brick.

        Returns:
            A tuple containing (width, height).
        """
        return (self.width, self.height)

    def is_colliding(self, other_x: float, other_y: float, other_radius: float) -> bool:
        """Check if the brick is colliding with a ball.

        Args:
            other_x: X coordinate of the other object (ball).
            other_y: Y coordinate of the other object (ball).
            other_radius: Radius of the other object (ball).

        Returns:
            True if there is a collision, False otherwise.
        """
        # Calculate the closest point on the brick to the ball
        closest_x = max(self.x, min(other_x, self.x + self.width))
        closest_y = max(self.y, min(other_y, self.y + self.height))

        # Calculate the distance between the ball's center and this closest point
        distance_x = other_x - closest_x
        distance_y = other_y - closest_y

        # If the distance is less than the ball's radius, there's a collision
        return (distance_x ** 2 + distance_y ** 2) < (other_radius ** 2)