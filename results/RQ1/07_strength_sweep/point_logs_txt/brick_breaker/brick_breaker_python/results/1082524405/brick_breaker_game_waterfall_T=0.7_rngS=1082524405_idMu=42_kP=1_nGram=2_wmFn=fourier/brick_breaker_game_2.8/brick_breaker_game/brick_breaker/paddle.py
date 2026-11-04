"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary checking within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """
    
    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, 
                 speed: float = 8.0, color: Tuple[int, int, int] = (255, 255, 255)):
        """
        Initialize the paddle with position, size, and movement properties.
        
        Args:
            x (float): Initial x coordinate of the paddle's center
            y (float): Initial y coordinate of the paddle's center
            width (int): Width of the paddle in pixels
            height (int): Height of the paddle in pixels
            speed (float): Movement speed of the paddle
            color (Tuple[int, int, int]): RGB color tuple for the paddle
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self.color = color
        
        # Create a rectangle representing the paddle's bounding box
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
    
    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction (int): Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed
        
        # Update the rectangle position
        self.rect.x = int(self.x - self.width // 2)
    
    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the horizontal screen boundaries.
        
        Args:
            screen_width (int): Width of the game screen
        """
        # Ensure paddle doesn't go past left edge
        if self.rect.left < 0:
            self.rect.left = 0
            self.x = self.rect.centerx
            
        # Ensure paddle doesn't go past right edge
        if self.rect.right > screen_width:
            self.rect.right = screen_width
            self.x = self.rect.centerx