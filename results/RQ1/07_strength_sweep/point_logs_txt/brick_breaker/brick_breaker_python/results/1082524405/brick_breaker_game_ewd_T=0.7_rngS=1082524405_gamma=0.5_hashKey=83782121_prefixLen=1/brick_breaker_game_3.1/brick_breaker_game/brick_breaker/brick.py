"""
Brick implementation for the Brick Breaker game.

This module defines the Brick class responsible for managing the brick's
state, position, and destruction behavior within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 100, height: int = 20) -> None:
        """
        Initialize the brick with position and size.

        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 100)
            height: Height of the brick (default: 20)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.alive = True
        self.rect = pygame.Rect(x, y, width, height)

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        This method sets the brick's alive status to False and updates
        its rectangle to an invalid position.
        """
        self.alive = False
        # Move the rect off-screen to prevent further collisions
        self.rect.x = -1000
        self.rect.y = -1000