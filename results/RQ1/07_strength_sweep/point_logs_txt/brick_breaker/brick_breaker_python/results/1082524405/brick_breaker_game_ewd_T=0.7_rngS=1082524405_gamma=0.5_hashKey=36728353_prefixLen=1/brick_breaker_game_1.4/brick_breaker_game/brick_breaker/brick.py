"""
Brick entity for the brick breaker game.

This module defines the Brick class which represents the bricks in the game.
The brick handles its state and destruction behavior.
"""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 50.0, height: float = 20.0) -> None:
        """
        Initialize the brick.

        Args:
            x: Initial x coordinate of the brick
            y: Initial y coordinate of the brick
            width: Width of the brick
            height: Height of the brick
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.

        Sets the destroyed flag to True, indicating the brick should be removed from the game.
        """
        self.destroyed = True

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the brick.

        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )