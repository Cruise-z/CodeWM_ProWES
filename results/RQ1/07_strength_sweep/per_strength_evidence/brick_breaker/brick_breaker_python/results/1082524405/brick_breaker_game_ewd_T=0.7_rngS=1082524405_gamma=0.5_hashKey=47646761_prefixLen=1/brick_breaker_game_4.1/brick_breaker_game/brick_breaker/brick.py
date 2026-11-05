"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20) -> None:
        """
        Initialize a new brick.
        
        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.destroyed = False
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the bounding rectangle of the brick.
        
        Returns:
            pygame.Rect representing the brick's boundaries
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.x,
                self.y,
                self.width,
                self.height
            )
        return self._rect

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will not be rendered or interacted with
        during gameplay.
        """
        self.destroyed = True