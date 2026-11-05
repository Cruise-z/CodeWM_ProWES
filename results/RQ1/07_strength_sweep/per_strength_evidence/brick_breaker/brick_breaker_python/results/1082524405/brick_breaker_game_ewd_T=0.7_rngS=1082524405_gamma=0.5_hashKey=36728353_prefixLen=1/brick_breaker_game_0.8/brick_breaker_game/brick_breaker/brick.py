"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20) -> None:
        """
        Initialize the brick.

        Args:
            x: Initial x coordinate of the brick center
            y: Initial y coordinate of the brick center
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.is_destroyed = False
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular representation of the brick.

        Returns:
            pygame.Rect: Rectangle representing the brick's boundaries
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.x - self.width // 2,
                self.y - self.height // 2,
                self.width,
                self.height
            )
        return self._rect

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        """
        self.is_destroyed = True