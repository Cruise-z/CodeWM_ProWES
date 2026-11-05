"""
Brick entity for the brick breaker game.

This module defines the Brick class responsible for managing the brick's
state and destruction behavior within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks can be destroyed by the ball and disappear from the game when hit.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize the brick with position, size, and color.
        
        Args:
            x (float): X-coordinate of the brick's top-left corner
            y (float): Y-coordinate of the brick's top-left corner
            width (int): Width of the brick (default: 75)
            height (int): Height of the brick (default: 20)
            color (Tuple[int, int, int]): RGB color tuple (default: red)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.color = color
        self._rect = pygame.Rect(x, y, width, height)
        self.destroyed = False

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular bounding box of the brick.
        
        Returns:
            pygame.Rect: The rectangle representing the brick's position and size
        """
        return self._rect

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactive
        in the game.
        """
        self.destroyed = True