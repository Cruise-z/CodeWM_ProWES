"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and visual representation.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and provide points when broken.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick's center
            y: Initial y-coordinate of the brick's center
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
            color: RGB color tuple for the brick (default: red)
        """
        self.width = width
        self.height = height
        self.color = color
        self._rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        self.destroyed = False

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the brick's rectangle representation.
        
        Returns:
            pygame.Rect: Rectangle representing the brick's position and size
        """
        return self._rect

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will not be rendered or interacted with.
        """
        self.destroyed = True