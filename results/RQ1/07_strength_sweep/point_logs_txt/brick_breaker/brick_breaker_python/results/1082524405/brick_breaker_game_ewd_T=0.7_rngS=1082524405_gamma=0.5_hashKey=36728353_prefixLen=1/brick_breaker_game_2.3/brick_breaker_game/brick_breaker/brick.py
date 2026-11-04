"""Brick entity for the brick breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, position: Tuple[int, int] = (0, 0),
                 width: int = 75,
                 height: int = 20,
                 color: Tuple[int, int, int] = (255, 255, 255),
                 points: int = 10):
        """Initialize the brick.

        Args:
            position: Position of the brick (x, y).
            width: Width of the brick.
            height: Height of the brick.
            color: RGB color tuple for the brick.
            points: Points awarded when the brick is destroyed.
        """
        self.position = list(position)
        self.width = width
        self.height = height
        self.color = color
        self.points = points
        self._rect = None
        self.destroyed = False

    @property
    def rect(self) -> pygame.Rect:
        """Get the rectangular bounding box of the brick.

        Returns:
            pygame.Rect: The rectangle representing the brick's position and size.
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.position[0],
                self.position[1],
                self.width,
                self.height
            )
        return self._rect

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.destroyed = True
        self._rect = None  # Invalidate cached rect