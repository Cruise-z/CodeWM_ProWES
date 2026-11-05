"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction mechanics.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize the brick with position, size, and color.
        
        Args:
            x (float): Initial x-coordinate of the brick.
            y (float): Initial y-coordinate of the brick.
            width (int): Width of the brick (default: 75).
            height (int): Height of the brick (default: 20).
            color (Tuple[int, int, int]): RGB color tuple for the brick (default: red).
        """
        self.width = width
        self.height = height
        self.color = color
        
        # Create a rectangle representing the brick's position and size
        self.rect = pygame.Rect(x, y, width, height)
        
        # Track whether the brick is destroyed
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick should no longer be rendered or collide.
        """
        self.destroyed = True