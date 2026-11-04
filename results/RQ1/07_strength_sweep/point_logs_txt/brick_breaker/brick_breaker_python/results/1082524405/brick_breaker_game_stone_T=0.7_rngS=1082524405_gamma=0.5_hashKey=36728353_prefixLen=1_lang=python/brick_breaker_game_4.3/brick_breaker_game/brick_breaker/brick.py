"""Brick entity for the brick breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, position: Tuple[int, int], width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize the brick.

        Args:
            position: Position (x, y) of the brick
            width: Width of the brick
            height: Height of the brick
            color: RGB color tuple of the brick
        """
        self.width = width
        self.height = height
        self.color = color
        self.position = list(position)
        self._rect = None
        self.destroyed = False

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular representation of the brick.

        Returns:
            pygame.Rect representing the brick's position and size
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
        """
        Mark the brick as destroyed.
        """
        self.destroyed = True