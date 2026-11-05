"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction logic within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float = 50.0, height: float = 20.0) -> None:
        """
        Initialize the brick with position and size.

        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 50.0)
            height: Height of the brick (default: 20.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x, y, width, height)
        self.destroyed = False

    def destroy(self) -> bool:
        """
        Mark the brick as destroyed.

        Returns:
            True if the brick was successfully destroyed, False if already destroyed
        """
        if self.destroyed:
            return False
        
        self.destroyed = True
        return True