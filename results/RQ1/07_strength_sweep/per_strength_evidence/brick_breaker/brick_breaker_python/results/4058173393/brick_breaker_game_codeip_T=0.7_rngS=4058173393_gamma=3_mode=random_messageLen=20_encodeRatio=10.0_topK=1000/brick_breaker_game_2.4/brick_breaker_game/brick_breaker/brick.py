"""Brick entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """Initialize the brick.

        Args:
            x: X coordinate of the brick's top-left corner
            y: Y coordinate of the brick's top-left corner
            width: Width of the brick
            height: Height of the brick
            color: RGB color tuple of the brick
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.color = color
        self.rect = pygame.Rect(x, y, width, height)
        self.destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.destroyed = True

    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed.

        Returns:
            bool: True if the brick is destroyed, False otherwise
        """
        return self.destroyed