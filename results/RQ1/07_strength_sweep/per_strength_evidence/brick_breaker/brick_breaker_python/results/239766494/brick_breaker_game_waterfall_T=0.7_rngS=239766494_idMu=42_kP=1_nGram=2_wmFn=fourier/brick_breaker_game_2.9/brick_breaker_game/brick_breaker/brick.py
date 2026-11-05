"""Brick entity for the brick breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, position: Tuple[int, int], width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """Initialize the brick with position, dimensions, and color.
        
        Args:
            position: Position of the brick (x, y).
            width: Width of the brick.
            height: Height of the brick.
            color: RGB color tuple of the brick.
        """
        self.position = list(position)
        self.width = width
        self.height = height
        self.color = color
        self.rect = pygame.Rect(
            self.position[0],
            self.position[1],
            self.width,
            self.height
        )
        self.destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.destroyed = True