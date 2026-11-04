"""Brick entity for the brick breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20):
        """Initialize the brick.

        Args:
            x: Initial x coordinate of the brick.
            y: Initial y coordinate of the brick.
            width: Width of the brick (default: 75).
            height: Height of the brick (default: 20).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = (255, 0, 0)  # Red color
        self.is_destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.is_destroyed = True

    @property
    def rect(self) -> pygame.Rect:
        """Get the rectangular area of the brick.

        Returns:
            pygame.Rect: Rectangle representing the brick's position and size.
        """
        return pygame.Rect(
            int(self.x),
            int(self.y),
            self.width,
            self.height
        )