"""Brick entity for the brick breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, position: Tuple[float, float], width: int = 80, height: int = 30,
                 color: Tuple[int, int, int] = (255, 255, 255), points: int = 10):
        """Initialize the brick.
        
        Args:
            position: Initial position of the brick (x, y).
            width: Width of the brick.
            height: Height of the brick.
            color: RGB color tuple for the brick.
            points: Points awarded when the brick is destroyed.
        """
        self.position = list(position)
        self.width = width
        self.height = height
        self.color = color
        self.points = points
        self.rect = pygame.Rect(
            self.position[0],
            self.position[1],
            self.width,
            self.height
        )
        self.destroyed = False

    def destroy(self) -> bool:
        """Mark the brick as destroyed.
        
        Returns:
            True if the brick was successfully destroyed, False if already destroyed.
        """
        if not self.destroyed:
            self.destroyed = True
            return True
        return False

    def get_rect(self) -> pygame.Rect:
        """Get the rectangular boundary of the brick.
        
        Returns:
            The rectangle representing the brick's bounds.
        """
        return self.rect

    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed.
        
        Returns:
            True if the brick is destroyed, False otherwise.
        """
        return self.destroyed