"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction behavior within the game.
"""

from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float, health: int = 1) -> None:
        """
        Initialize a new Brick instance.

        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick
            height: Height of the brick
            health: Health points of the brick (default is 1)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.health = health
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.

        This method sets the brick's destroyed flag to True and decreases its health.
        """
        self.health = 0
        self.destroyed = True