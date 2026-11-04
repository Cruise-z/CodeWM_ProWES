"""
Brick implementation for the Brick Breaker game.

This module defines the Brick class responsible for managing the brick's
state and destruction behavior within the game.
"""

from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float = 50.0, height: float = 20.0) -> None:
        """
        Initialize a new Brick instance.

        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 50.0)
            height: Height of the brick (default: 20.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.alive = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        This method sets the brick's alive status to False, indicating
        that it should no longer be rendered or interacted with in the game.
        """
        self.alive = False

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the brick.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)