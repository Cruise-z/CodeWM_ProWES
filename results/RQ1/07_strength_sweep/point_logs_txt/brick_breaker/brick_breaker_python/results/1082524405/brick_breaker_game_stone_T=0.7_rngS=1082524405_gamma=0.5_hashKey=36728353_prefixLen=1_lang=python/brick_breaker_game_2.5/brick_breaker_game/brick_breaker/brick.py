"""Brick entity for the brick breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 75.0,
                 height: float = 20.0, color: Tuple[int, int, int] = (255, 0, 0)):
        """Initialize the brick.

        Args:
            x: Initial x position of the brick.
            y: Initial y position of the brick.
            width: Width of the brick.
            height: Height of the brick.
            color: RGB color tuple of the brick.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self._rect = None
        self.destroyed = False

    def get_rect(self) -> pygame.Rect:
        """Get the rectangular area of the brick.

        Returns:
            pygame.Rect representing the brick's boundaries.
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.x,
                self.y,
                self.width,
                self.height
            )
        else:
            self._rect.x = self.x
            self._rect.y = self.y
        return self._rect

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.destroyed = True

    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed.

        Returns:
            True if the brick is destroyed, False otherwise.
        """
        return self.destroyed