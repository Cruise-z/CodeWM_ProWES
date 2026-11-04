"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which represents the bricks in the game,
including their position, size, and destruction behavior.
"""

from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 50, height: int = 20) -> None:
        """
        Initialize a new Brick instance.

        Args:
            x: The initial x-coordinate of the brick.
            y: The initial y-coordinate of the brick.
            width: The width of the brick (default: 50).
            height: The height of the brick (default: 20).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.destroyed = False
        self.points = 10

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        """
        self.destroyed = True

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the brick.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates.
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )