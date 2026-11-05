"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle's top-left corner.
            y (float): Initial y-coordinate of the paddle's top-left corner.
            width (int): Width of the paddle in pixels. Defaults to 100.
            height (int): Height of the paddle in pixels. Defaults to 15.
            speed (float): Movement speed of the paddle. Defaults to 8.0.
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: str, screen_width: int) -> None:
        """
        Move the paddle horizontally within screen boundaries.
        
        Args:
            direction (str): The direction to move - 'left' or 'right'.
            screen_width (int): The width of the game screen for boundary checking.
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Ensure paddle stays within screen boundaries
        self.x = max(0, min(self.x, screen_width - self.width))
        
        # Update the rectangle position
        self.rect.x = int(self.x)
        self.rect.y = int(self.y)