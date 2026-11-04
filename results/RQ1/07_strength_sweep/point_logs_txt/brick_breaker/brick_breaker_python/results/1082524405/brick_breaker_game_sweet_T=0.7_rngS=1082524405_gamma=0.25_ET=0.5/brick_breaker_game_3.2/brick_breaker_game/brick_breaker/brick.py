"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
including whether it's alive or destroyed.
"""

from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float = 60.0, height: float = 20.0) -> None:
        """
        Initialize a new Brick instance.

        Args:
            x: Initial x-coordinate of the brick's top-left corner
            y: Initial y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 60.0)
            height: Height of the brick (default: 20.0)
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.alive: bool = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.

        This method sets the brick's alive status to False, indicating
        that it should no longer be rendered or considered in game logic.
        """
        self.alive = False

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the brick's bounding box coordinates.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )