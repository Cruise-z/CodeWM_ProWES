"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state
and destruction behavior within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """
        Initialize the brick with position, size, and color.

        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
            color: RGB color tuple of the brick (default: (255, 0, 0))
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.rect = pygame.Rect(x, y, width, height)
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        This method sets the destroyed flag to True and updates the rectangle
        to a zero-size rectangle to indicate it's no longer visible.
        """
        self.destroyed = True
        self.rect = pygame.Rect(0, 0, 0, 0)