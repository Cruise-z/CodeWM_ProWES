"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction behavior within the game.
"""

from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float, hit_points: int = 1) -> None:
        """
        Initialize the brick with position, size, and durability.

        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick
            height: Height of the brick
            hit_points: Number of hits required to destroy the brick (default: 1)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.hit_points = hit_points
        self.is_destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        This method reduces the brick's hit points and marks it as destroyed
        when hit points reach zero.
        """
        self.hit_points -= 1
        if self.hit_points <= 0:
            self.is_destroyed = True