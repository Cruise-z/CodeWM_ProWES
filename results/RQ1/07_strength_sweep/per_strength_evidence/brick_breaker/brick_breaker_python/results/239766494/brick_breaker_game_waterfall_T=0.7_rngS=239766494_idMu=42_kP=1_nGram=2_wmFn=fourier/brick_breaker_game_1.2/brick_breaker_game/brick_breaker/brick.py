"""Brick entity for the brick breaker game."""

import pygame


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """Initialize the brick with position and dimensions.
        
        Args:
            x: Initial x coordinate of the brick.
            y: Initial y coordinate of the brick.
            width: Width of the brick.
            height: Height of the brick.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.is_destroyed = False
        self.rect = pygame.Rect(x, y, width, height)

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.is_destroyed = True