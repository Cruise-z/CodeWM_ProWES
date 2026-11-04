"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction behavior within the game.
"""

import pygame


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float, color: tuple[int, int, int]) -> None:
        """
        Initialize a new Brick instance.

        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick
            height: Height of the brick
            color: RGB color tuple of the brick
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.

        This method sets the destroyed flag to True, indicating
        that the brick should no longer be rendered or processed.
        """
        self.destroyed = True

    def get_rect(self) -> pygame.Rect:
        """
        Get the rectangular area of the brick.

        Returns:
            A pygame.Rect representing the brick's current position and size
        """
        return pygame.Rect(
            int(self.x),
            int(self.y),
            int(self.width),
            int(self.height)
        )