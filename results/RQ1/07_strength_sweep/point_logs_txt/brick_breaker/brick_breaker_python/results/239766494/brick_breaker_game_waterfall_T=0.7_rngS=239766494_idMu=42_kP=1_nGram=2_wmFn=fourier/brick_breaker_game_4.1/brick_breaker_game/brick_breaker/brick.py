"""Brick entity for the brick breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float = 0, y: float = 0, width: int = 75, height: int = 20):
        """Initialize the brick.
        
        Args:
            x: Initial x position of the brick.
            y: Initial y position of the brick.
            width: Width of the brick.
            height: Height of the brick.
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x, y, width, height)
        self.is_destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.is_destroyed = True