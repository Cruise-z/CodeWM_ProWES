"""Brick entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, position: Tuple[int, int], width: int = 75,
                 height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """Initialize the brick.

        Args:
            position: Position of the brick (x, y).
            width: Width of the brick.
            height: Height of the brick.
            color: RGB color tuple for the brick.
        """
        self.width = width
        self.height = height
        self.color = color
        self.rect = pygame.Rect(position[0], position[1], width, height)
        self.destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.destroyed = True