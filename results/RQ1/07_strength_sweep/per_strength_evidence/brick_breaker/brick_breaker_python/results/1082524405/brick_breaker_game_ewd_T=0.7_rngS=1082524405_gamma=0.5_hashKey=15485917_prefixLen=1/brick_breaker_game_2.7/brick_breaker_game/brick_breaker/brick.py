"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float, health: int) -> None:
        """Initialize the brick with position, dimensions, and health.

        Args:
            x: The x-coordinate of the brick's top-left corner.
            y: The y-coordinate of the brick's top-left corner.
            width: The width of the brick.
            height: The height of the brick.
            health: The health points of the brick (determines how many hits it takes to break).
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.health: int = health
        self.max_health: int = health
        self.alive: bool = True

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.alive = False