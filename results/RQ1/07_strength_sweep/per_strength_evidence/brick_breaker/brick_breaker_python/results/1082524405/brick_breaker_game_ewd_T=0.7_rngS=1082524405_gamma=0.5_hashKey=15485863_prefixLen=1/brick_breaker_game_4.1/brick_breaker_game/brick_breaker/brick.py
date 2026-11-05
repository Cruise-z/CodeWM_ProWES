"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state
and destruction logic within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: int, y: int, width: int, height: int) -> None:
        """
        Initialize the brick with position and size.

        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick
            height: Height of the brick
        """
        self.rect = pygame.Rect(x, y, width, height)
        self.alive = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        This method sets the brick's alive status to False, indicating
        that it should no longer be rendered or interacted with.
        """
        self.alive = False