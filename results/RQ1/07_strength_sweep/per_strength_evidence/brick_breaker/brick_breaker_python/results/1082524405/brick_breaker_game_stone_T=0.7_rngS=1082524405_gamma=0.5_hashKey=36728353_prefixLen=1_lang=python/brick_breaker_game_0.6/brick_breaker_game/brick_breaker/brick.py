"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and visual representation within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks are destroyed when hit by the ball. Each brick has a color
    and can be in either an intact or destroyed state.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize a new Brick instance.
        
        Args:
            x (float): X-coordinate of the brick's top-left corner.
            y (float): Y-coordinate of the brick's top-left corner.
            width (int): Width of the brick (default: 75).
            height (int): Height of the brick (default: 20).
            color (Tuple[int, int, int]): RGB color tuple for the brick (default: red).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.destroyed = False
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular representation of the brick.
        
        Returns:
            pygame.Rect: Rectangle representing the brick's position and size.
        """
        if self._rect is None:
            self._rect = pygame.Rect(self.x, self.y, self.width, self.height)
        return self._rect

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
            bool: True if the brick is destroyed, False otherwise.
        """
        return self.destroyed