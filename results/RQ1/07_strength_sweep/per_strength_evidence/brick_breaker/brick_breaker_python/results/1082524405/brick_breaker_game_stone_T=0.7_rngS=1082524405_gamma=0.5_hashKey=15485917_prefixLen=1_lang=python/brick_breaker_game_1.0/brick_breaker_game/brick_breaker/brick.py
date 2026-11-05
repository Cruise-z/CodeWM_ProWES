"""
Brick entity for the Brick Breaker game.

This module defines the Brick class responsible for handling
brick state and destruction within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score
    when broken.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20,
                 color: Tuple[int, int, int] = (255, 0, 0), points: int = 10):
        """
        Initialize a new Brick instance.
        
        Args:
            x (float): Initial x-coordinate of the brick's center.
            y (float): Initial y-coordinate of the brick's center.
            width (int): Width of the brick in pixels.
            height (int): Height of the brick in pixels.
            color (Tuple[int, int, int]): RGB color tuple for the brick.
            points (int): Points awarded when this brick is destroyed.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.points = points
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactive
        in the game.
        """
        self.destroyed = True