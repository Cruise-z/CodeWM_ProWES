"""
Brick entity for the brick breaker game.

This module implements the Brick class which handles the brick's state,
destruction logic, and visual representation within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: int, y: int, width: int = 60, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """
        Initialize the brick.

        Args:
            x: X coordinate of the brick's top-left corner
            y: Y coordinate of the brick's top-left corner
            width: Width of the brick (default: 60)
            height: Height of the brick (default: 20)
            color: RGB color tuple of the brick (default: red)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.exists = True
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular representation of the brick.

        Returns:
            pygame.Rect: Rectangle representing the brick's boundaries
        """
        if self._rect is None:
            self._rect = pygame.Rect(self.x, self.y, self.width, self.height)
        return self._rect

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.

        Sets the exists flag to False, indicating the brick should be removed from the game.
        """
        self.exists = False