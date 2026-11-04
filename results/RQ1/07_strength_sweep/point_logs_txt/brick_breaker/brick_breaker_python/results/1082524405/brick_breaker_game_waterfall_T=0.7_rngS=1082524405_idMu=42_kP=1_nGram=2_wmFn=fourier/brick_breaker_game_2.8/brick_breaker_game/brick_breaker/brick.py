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
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """
    
    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, 
                 color: Tuple[int, int, int] = (255, 0, 0), points: int = 10):
        """
        Initialize the brick with position, size, appearance, and score value.
        
        Args:
            x (float): X coordinate of the brick's center
            y (float): Y coordinate of the brick's center
            width (int): Width of the brick in pixels
            height (int): Height of the brick in pixels
            color (Tuple[int, int, int]): RGB color tuple for the brick
            points (int): Points awarded when this brick is destroyed
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.points = points
        self.destroyed = False
        
        # Create a rectangle representing the brick's bounding box
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
    
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick should no longer be drawn or considered
        in collision detection.
        """
        self.destroyed = True