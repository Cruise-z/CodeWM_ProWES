"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state
and destruction within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score
    when broken.
    """
    
    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, 
                 color: Tuple[int, int, int] = (255, 0, 0), points: int = 10):
        """
        Initialize the brick with position, size, appearance, and score value.
        
        Args:
            x (float): Initial x-coordinate of the brick
            y (float): Initial y-coordinate of the brick
            width (int): Width of the brick (default: 75)
            height (int): Height of the brick (default: 20)
            color (Tuple[int, int, int]): RGB color tuple (default: red)
            points (int): Points awarded when brick is destroyed (default: 10)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.points = points
        self.destroyed = False
        
        # Create rectangle representation for collision detection
        self.rect = pygame.Rect(x, y, width, height)
    
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick should no longer be rendered or considered
        for collision detection.
        """
        self.destroyed = True