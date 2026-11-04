"""
Brick implementation for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction logic.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed when hit by the ball, contributing to the player's score.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize the Brick with position, dimensions, and color.
        
        Args:
            x (float): X-coordinate of the brick's top-left corner.
            y (float): Y-coordinate of the brick's top-left corner.
            width (int): Width of the brick (default: 75).
            height (int): Height of the brick (default: 20).
            color (Tuple[int, int, int]): RGB color tuple for the brick (default: red).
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
        Get the rectangular representation of the brick.
        
        Returns:
            pygame.Rect: Rectangle representing the brick's position and size.
        """
        self._rect.x = int(self.x)
        self._rect.y = int(self.y)
        return self._rect

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick should no longer be rendered or considered
        in collision detection.
        """
        self.destroyed = True