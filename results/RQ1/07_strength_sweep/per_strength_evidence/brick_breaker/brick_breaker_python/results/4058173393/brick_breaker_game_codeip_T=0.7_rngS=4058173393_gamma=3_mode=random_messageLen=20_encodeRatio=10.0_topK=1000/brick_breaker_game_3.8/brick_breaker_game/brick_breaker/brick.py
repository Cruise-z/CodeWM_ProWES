"""Brick entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: int, y: int, width: int = 75, height: int = 20, health: int = 1):
        """Initialize the brick.

        Args:
            x: X coordinate of the brick's top-left corner
            y: Y coordinate of the brick's top-left corner
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
            health: Health points of the brick (default: 1)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.health = health
        self.rect = pygame.Rect(x, y, width, height)
        self.color = (255, 0, 0)  # Default red color

    def destroy(self) -> bool:
        """Destroy the brick by reducing its health.

        Returns:
            True if the brick is destroyed (health <= 0), False otherwise
        """
        self.health -= 1
        if self.health <= 0:
            self.rect = pygame.Rect(0, 0, 0, 0)  # Mark as destroyed
            return True
        return False

    def is_destroyed(self) -> bool:
        """Check if the brick is destroyed.

        Returns:
            True if the brick is destroyed, False otherwise
        """
        return self.health <= 0

    def set_color(self, color: Tuple[int, int, int]) -> None:
        """Set the color of the brick.

        Args:
            color: RGB color tuple (r, g, b)
        """
        self.color = color