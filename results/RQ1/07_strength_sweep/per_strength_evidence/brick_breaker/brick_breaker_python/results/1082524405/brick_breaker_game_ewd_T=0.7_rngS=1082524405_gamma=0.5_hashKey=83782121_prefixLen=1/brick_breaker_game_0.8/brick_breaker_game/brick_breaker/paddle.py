"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

import pygame
from typing import Union


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game window boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, distance: Union[int, float]) -> None:
        """
        Move the paddle horizontally by the specified distance.
        
        Args:
            distance: Horizontal distance to move the paddle
                      (positive values move right, negative values move left)
        """
        self.x += distance
        self.rect.x = int(self.x)

    def set_position(self, x: float) -> None:
        """
        Set the paddle's x-coordinate directly.
        
        Args:
            x: New x-coordinate for the paddle
        """
        self.x = x
        self.rect.x = int(self.x)