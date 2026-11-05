"""
Brick entity for the brick breaker game.

This module defines the Brick class which represents the bricks in the game.
Each brick has a position, size, and health status.
"""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float, health: int) -> None:
        """
        Initialize a new Brick instance.

        Args:
            x: The x-coordinate of the brick's top-left corner.
            y: The y-coordinate of the brick's top-left corner.
            width: The width of the brick.
            height: The height of the brick.
            health: The health points of the brick. When health reaches 0, the brick is destroyed.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.health = health
        self.is_alive = True

    def destroy(self) -> None:
        """
        Destroy the brick by reducing its health to zero.

        Once destroyed, the brick cannot be hit again.
        """
        self.health = 0
        self.is_alive = False

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the brick.

        Returns:
            A tuple representing the brick's bounding box as (x, y, width, height).
        """
        return (self.x, self.y, self.width, self.height)