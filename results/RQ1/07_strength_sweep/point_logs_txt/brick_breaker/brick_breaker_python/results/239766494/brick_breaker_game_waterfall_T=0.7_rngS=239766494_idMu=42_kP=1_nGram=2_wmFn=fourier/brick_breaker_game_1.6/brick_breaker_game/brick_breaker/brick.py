"""Brick entity for the brick breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game.
    
    Attributes:
        rect: A pygame.Rect representing the brick's position and size.
        color: The color of the brick.
        destroyed: A boolean indicating whether the brick has been destroyed.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """Initialize the brick with position, size, and color.
        
        Args:
            x: X-coordinate of the brick's top-left corner.
            y: Y-coordinate of the brick's top-left corner.
            width: Width of the brick (default: 75).
            height: Height of the brick (default: 20).
            color: RGB color tuple of the brick (default: red).
        """
        self.rect = pygame.Rect(x, y, width, height)
        self.color = color
        self.destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.destroyed = True