"""
Brick entity for the brick breaker game.

This module defines the Brick class which represents the bricks in the game.
Each brick has a position, size, and health status.
"""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float, health: int = 1) -> None:
        """
        Initialize a new Brick instance.

        Args:
            x: The x-coordinate of the brick's top-left corner.
            y: The y-coordinate of the brick's top-left corner.
            width: The width of the brick.
            height: The height of the brick.
            health: The health points of the brick (default is 1).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.health = health
        self.is_alive = True

    def destroy(self) -> None:
        """
        Destroy the brick by reducing its health and marking it as dead if health reaches zero.
        
        A brick is considered destroyed when its health drops to zero or below.
        """
        self.health -= 1
        if self.health <= 0:
            self.is_alive = False

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the brick.

        Returns:
            A tuple containing (x, y, width, height) representing the brick's bounds.
        """
        return (self.x, self.y, self.width, self.height)