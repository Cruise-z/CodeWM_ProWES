"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which represents the bricks in the game,
including their position, size, and destruction state.
"""

from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 60, height: int = 20) -> None:
        """
        Initialize the brick with position and dimensions.

        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 60)
            height: Height of the brick (default: 20)
        """
        self.x: float = x
        self.y: float = y
        self.width: int = width
        self.height: int = height
        self.exists: bool = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        """
        self.exists = False

    def get_bounds(self) -> tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the brick.

        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )