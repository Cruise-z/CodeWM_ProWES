"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and rendering.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 60, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """
        Initialize the brick with position, size, and color.

        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 60)
            height: Height of the brick (default: 20)
            color: RGB color tuple of the brick (default: red)
        """
        self.rect = pygame.Rect(x, y, width, height)
        self.color = color
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        """
        self.destroyed = True