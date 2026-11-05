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
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize a new Brick instance.
        
        Args:
            x (float): Initial x-coordinate of the brick center
            y (float): Initial y-coordinate of the brick center
            width (int): Width of the brick (default: 75)
            height (int): Height of the brick (default: 20)
            color (Tuple[int, int, int]): RGB color of the brick (default: red)
        """
        self.width = width
        self.height = height
        self.color = color
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        self.destroyed = False
        
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        """
        self.destroyed = True
        
    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            bool: True if the brick is destroyed, False otherwise
        """
        return self.destroyed
        
    def get_center(self) -> Tuple[float, float]:
        """
        Get the center coordinates of the brick.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the brick's center
        """
        return (self.rect.centerx, self.rect.centery)