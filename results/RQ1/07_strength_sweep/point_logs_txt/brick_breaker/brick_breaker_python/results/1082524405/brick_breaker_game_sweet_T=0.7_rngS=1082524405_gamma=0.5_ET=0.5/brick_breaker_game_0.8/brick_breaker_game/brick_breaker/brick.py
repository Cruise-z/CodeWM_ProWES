"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which represents the bricks in the game,
including their state and destruction behavior.
"""

from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float = 75.0, height: float = 20.0) -> None:
        """
        Initialize a new Brick instance.

        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 75.0)
            height: Height of the brick (default: 20.0)
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.exists: bool = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        """
        self.exists = False

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the brick.

        Returns:
            A tuple containing (x, y) coordinates of the top-left corner
        """
        return (self.x, self.y)

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the brick.

        Returns:
            A tuple containing (x, y, width, height) representing the brick's bounds
        """
        return (self.x, self.y, self.width, self.height)

    def set_position(self, x: float, y: float) -> None:
        """
        Set the position of the brick.

        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y