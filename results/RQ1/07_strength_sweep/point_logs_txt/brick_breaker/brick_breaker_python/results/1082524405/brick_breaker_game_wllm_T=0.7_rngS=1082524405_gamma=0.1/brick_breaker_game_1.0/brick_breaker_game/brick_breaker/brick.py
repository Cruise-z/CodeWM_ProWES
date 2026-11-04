"""
Brick module for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
visibility, and destruction mechanics.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Each brick has a position, size, color, and visibility state.
    Bricks can be destroyed when hit by the ball.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """
        Initialize the Brick with position, size, and color.
        
        Args:
            x (float): X-coordinate of the brick's top-left corner
            y (float): Y-coordinate of the brick's top-left corner
            width (int): Width of the brick (default: 75)
            height (int): Height of the brick (default: 20)
            color (Tuple[int, int, int]): RGB color tuple (default: red)
        """
        self.width = width
        self.height = height
        self.color = color
        self.rect = pygame.Rect(x, y, width, height)
        self.visible = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or collideable.
        """
        self.visible = False