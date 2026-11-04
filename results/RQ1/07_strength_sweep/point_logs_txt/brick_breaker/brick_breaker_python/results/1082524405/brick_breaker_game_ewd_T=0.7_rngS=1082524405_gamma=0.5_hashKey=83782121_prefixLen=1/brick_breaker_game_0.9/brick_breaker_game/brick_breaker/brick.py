"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction behavior within the game.
"""

import pygame


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20) -> None:
        """
        Initialize the Brick.

        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.is_destroyed = False
        self.rect = pygame.Rect(x, y, width, height)

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.

        This method sets the brick's destroyed flag to True and updates
        its rectangle to an invalid position.
        """
        self.is_destroyed = True
        # Move the brick off-screen to effectively hide it
        self.rect.x = -1000
        self.rect.y = -1000