"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class responsible for handling
paddle movement and boundary constraints within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 6.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle center
            y (float): Initial y-coordinate of the paddle center
            width (int): Width of the paddle (default: 80)
            height (int): Height of the paddle (default: 10)
            speed (float): Movement speed of the paddle (default: 6.0)
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        self.speed = speed
        
    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction (int): Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.rect.x += direction * self.speed
        
    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the horizontal screen boundaries.
        
        Args:
            screen_width (int): Width of the game screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
        elif self.rect.right > screen_width:
            self.rect.right = screen_width
            
    def get_center(self) -> Tuple[float, float]:
        """
        Get the center coordinates of the paddle.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the paddle's center
        """
        return (self.rect.centerx, self.rect.centery)