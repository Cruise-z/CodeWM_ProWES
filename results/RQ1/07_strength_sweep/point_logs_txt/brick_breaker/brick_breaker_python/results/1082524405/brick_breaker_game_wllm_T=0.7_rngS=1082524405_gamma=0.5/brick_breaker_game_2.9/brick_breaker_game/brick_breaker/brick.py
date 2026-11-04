"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
visibility, and destruction mechanics within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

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
        self.width = width
        self.height = height
        self.color = color
        self.rect = pygame.Rect(x, y, width, height)
        self.visible = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick becomes invisible and cannot be collided with.
        """
        self.visible = False

    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            True if the brick is destroyed, False otherwise
        """
        return not self.visible