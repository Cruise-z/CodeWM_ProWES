"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game window boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize the paddle with position, size, and movement speed.
        
        Args:
            x (float): Initial x-coordinate of the paddle.
            y (float): Initial y-coordinate of the paddle.
            width (int): Width of the paddle (default: 100).
            height (int): Height of the paddle (default: 15).
            speed (float): Movement speed of the paddle (default: 8.0).
        """
        self.width = width
        self.height = height
        self.speed = speed
        
        # Create a rectangle representing the paddle's position and size
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: str) -> None:
        """
        Move the paddle horizontally in the specified direction.
        
        Args:
            direction (str): Direction to move ('left' or 'right').
        """
        if direction == 'left':
            self.rect.x -= self.speed
        elif direction == 'right':
            self.rect.x += self.speed

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the horizontal boundaries of the screen.
        
        Args:
            screen_width (int): Width of the game screen.
        """
        # Ensure paddle doesn't go off the left side
        if self.rect.left < 0:
            self.rect.left = 0
            
        # Ensure paddle doesn't go off the right side
        if self.rect.right > screen_width:
            self.rect.right = screen_width