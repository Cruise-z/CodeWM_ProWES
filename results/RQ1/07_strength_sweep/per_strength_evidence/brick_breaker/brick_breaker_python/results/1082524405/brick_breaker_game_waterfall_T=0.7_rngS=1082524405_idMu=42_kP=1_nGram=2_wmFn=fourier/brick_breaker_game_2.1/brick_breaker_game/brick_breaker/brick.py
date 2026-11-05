"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state,
position, and destruction behavior within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float = 0.0, y: float = 0.0, width: int = 75, height: int = 20):
        """
        Initialize the brick with position and size.

        Args:
            x: Initial x coordinate of the brick's top-left corner
            y: Initial y coordinate of the brick's top-left corner
            width: Width of the brick
            height: Height of the brick
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.is_active = True
        self.rect = pygame.Rect(x, y, width, height)

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be active and will not 
        participate in collision detection.
        """
        self.is_active = False