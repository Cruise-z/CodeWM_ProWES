"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game window boundaries.
    """
    
    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 8.0):
        """
        Initialize the paddle with position, size, and movement speed.
        
        Args:
            x (float): Initial x-coordinate of the paddle
            y (float): Initial y-coordinate of the paddle
            width (int): Width of the paddle (default: 80)
            height (int): Height of the paddle (default: 10)
            speed (float): Movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)
    
    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally based on the direction.
        
        Args:
            direction (int): Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += self.speed * direction
        self.rect.x = int(self.x)
    
    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the horizontal boundaries of the screen.
        
        Args:
            screen_width (int): Width of the game screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
            self.x = self.rect.left
        elif self.rect.right > screen_width:
            self.rect.right = screen_width
            self.x = self.rect.right - self.width