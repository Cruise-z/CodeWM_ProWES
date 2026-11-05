"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 60, height: int = 20) -> None:
        """
        Initialize a new Brick instance.

        Args:
            x: The x-coordinate of the brick's top-left corner
            y: The y-coordinate of the brick's top-left corner
            width: The width of the brick (default: 60)
            height: The height of the brick (default: 20)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = (255, 0, 0)  # Red color
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        """
        self.destroyed = True

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular area of the brick for collision detection.

        Returns:
            A pygame.Rect representing the brick's bounding box
        """
        return pygame.Rect(self.x, self.y, self.width, self.height)