"""Brick entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """Initialize the brick.

        Args:
            x: X position of the brick center
            y: Y position of the brick center
            width: Width of the brick
            height: Height of the brick
            color: RGB color tuple of the brick
        """
        self.width = width
        self.height = height
        self.color = color
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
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