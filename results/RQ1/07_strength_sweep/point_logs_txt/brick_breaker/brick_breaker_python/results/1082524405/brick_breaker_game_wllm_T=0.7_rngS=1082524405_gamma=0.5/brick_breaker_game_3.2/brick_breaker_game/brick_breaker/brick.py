"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
position, and destruction behavior within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20) -> None:
        """
        Initialize the brick with position and size.

        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.rect = pygame.Rect(x, y, width, height)
        self.destroyed = False

    def destroy(self) -> bool:
        """
        Mark the brick as destroyed.

        Returns:
            True if the brick was successfully destroyed, False if already destroyed
        """
        if not self.destroyed:
            self.destroyed = True
            return True
        return False