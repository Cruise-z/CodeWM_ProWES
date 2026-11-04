"""Brick entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 30.0, color: Tuple[int, int, int] = (255, 0, 0)):
        """Initialize the brick with position, size, and color.
        
        Args:
            x: x-coordinate of the brick's top-left corner
            y: y-coordinate of the brick's top-left corner
            width: Width of the brick
            height: Height of the brick
            color: RGB color tuple of the brick
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.rect = pygame.Rect(x, y, width, height)
        self.destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.destroyed = True