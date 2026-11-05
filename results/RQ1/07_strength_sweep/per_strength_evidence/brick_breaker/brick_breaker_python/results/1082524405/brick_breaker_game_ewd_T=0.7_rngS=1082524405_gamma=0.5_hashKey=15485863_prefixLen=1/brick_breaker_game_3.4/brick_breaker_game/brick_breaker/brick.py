"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and rendering.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """
        Initialize the brick with position, size, and color.

        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
            color: RGB color tuple of the brick (default: red)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.color = color
        self.rect = pygame.Rect(x, y, width, height)
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will not be rendered or participate in collisions.
        """
        self.destroyed = True

    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            True if the brick is destroyed, False otherwise
        """
        return self.destroyed

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the brick.
        
        Returns:
            Tuple of (x, y) coordinates
        """
        return (self.x, self.y)