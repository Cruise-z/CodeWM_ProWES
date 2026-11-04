"""Brick entity for the brick breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize the brick.

        Args:
            x: Initial x coordinate
            y: Initial y coordinate
            width: Width of the brick
            height: Height of the brick
            color: RGB color tuple of the brick
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x, y, width, height)
        self._color = color
        self._is_destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self._is_destroyed = True

    @property
    def color(self) -> Tuple[int, int, int]:
        """Get the color of the brick."""
        return self._color

    @color.setter
    def color(self, value: Tuple[int, int, int]) -> None:
        """Set the color of the brick."""
        self._color = value

    @property
    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed."""
        return self._is_destroyed