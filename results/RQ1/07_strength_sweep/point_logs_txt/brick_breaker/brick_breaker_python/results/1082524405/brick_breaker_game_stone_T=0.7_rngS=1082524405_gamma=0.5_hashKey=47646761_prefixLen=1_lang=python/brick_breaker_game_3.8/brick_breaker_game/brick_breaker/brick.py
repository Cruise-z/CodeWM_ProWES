"""
Brick implementation for the Brick Breaker game.

This module contains the Brick class which handles the brick's state,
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
        Initialize the Brick with position, size, and color.
        
        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
            color: RGB color tuple for the brick (default: red)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.color = color
        self._rect = pygame.Rect(x, y, width, height)
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will not be rendered or participate in collisions.
        """
        self.destroyed = True

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the brick's rectangle representation.
        
        Returns:
            pygame.Rect: Rectangle representing the brick's position and size
        """
        return self._rect

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the brick's position to specified coordinates.
        
        Args:
            x: New x-coordinate for the brick
            y: New y-coordinate for the brick
        """
        self.x = x
        self.y = y
        self._rect.x = int(x)
        self._rect.y = int(y)