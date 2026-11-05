"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: int = 8):
        """
        Initialize the paddle with position, size, and movement speed.
        
        Args:
            x (float): Initial x-coordinate of the paddle.
            y (float): Initial y-coordinate of the paddle.
            width (int): Width of the paddle (default: 100).
            height (int): Height of the paddle (default: 15).
            speed (int): Movement speed of the paddle (default: 8).
        """
        self.width = width
        self.height = height
        self.speed = speed
        
        # Create a rectangle representing the paddle's position and size
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: str, screen_width: int) -> None:
        """
        Move the paddle horizontally within screen boundaries.
        
        Args:
            direction (str): Direction to move ('left' or 'right').
            screen_width (int): Width of the game screen for boundary checking.
        """
        if direction == 'left':
            self.rect.x -= self.speed
        elif direction == 'right':
            self.rect.x += self.speed
            
        # Ensure paddle stays within screen bounds
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width