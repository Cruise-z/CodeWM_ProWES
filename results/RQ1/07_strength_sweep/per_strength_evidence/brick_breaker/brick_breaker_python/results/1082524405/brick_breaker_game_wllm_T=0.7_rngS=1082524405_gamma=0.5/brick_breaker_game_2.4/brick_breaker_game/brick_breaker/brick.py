"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and rendering within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize the brick with position and dimensions.

        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick
            height: Height of the brick
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.alive = True
        self.rect = pygame.Rect(x, y, width, height)

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.

        Sets the alive flag to False and updates the rectangle position
        to ensure it's no longer considered part of the game.
        """
        self.alive = False
        # Update rect to mark it as destroyed (optional but good practice)
        self.rect.x = -1000  # Move off-screen
        self.rect.y = -1000  # Move off-screen