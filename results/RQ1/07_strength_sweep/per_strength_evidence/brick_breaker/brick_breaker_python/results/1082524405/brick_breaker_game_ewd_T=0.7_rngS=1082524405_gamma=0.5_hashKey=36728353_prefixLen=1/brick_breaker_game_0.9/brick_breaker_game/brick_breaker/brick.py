"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: int, y: int, width: int = 75, height: int = 20) -> None:
        """
        Initialize the brick.

        Args:
            x: Initial x coordinate of the brick
            y: Initial y coordinate of the brick
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.exists = True
        self.rect = pygame.Rect(x, y, width, height)

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.

        Sets the exists flag to False and updates the rectangle to an invalid position.
        """
        self.exists = False
        # Move the rect to an invalid position when destroyed
        self.rect.x = -100
        self.rect.y = -100