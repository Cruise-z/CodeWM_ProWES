"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and visualization within the game.
"""

import pygame
from typing import Tuple, Optional


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """
        Initialize the brick with position, size, and color.

        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
            color: RGB color tuple of the brick (default: (255, 0, 0) - red)
        """
        self.width = width
        self.height = height
        self.color = color
        self.rect = pygame.Rect(x, y, width, height)
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will not be drawn or considered in collision detection.
        """
        self.destroyed = True

    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            True if the brick is destroyed, False otherwise
        """
        return self.destroyed

    def draw(self, screen: pygame.Surface) -> None:
        """
        Draw the brick on the given screen.
        
        Args:
            screen: Pygame surface to draw the brick on
        """
        if not self.destroyed:
            pygame.draw.rect(screen, self.color, self.rect)