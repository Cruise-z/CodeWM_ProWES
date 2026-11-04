"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    to prevent the ball from falling below the screen.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 8.0):
        """
        Initialize the paddle with starting position and movement properties.
        
        Args:
            x (float): Initial x-coordinate of the paddle center
            y (float): Initial y-coordinate of the paddle center
            width (int): Width of the paddle (default: 80)
            height (int): Height of the paddle (default: 10)
            speed (float): Horizontal movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally based on the given direction.
        
        Args:
            direction (int): Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += self.speed * direction
        self.rect.x = int(self.x - self.width // 2)

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the horizontal boundaries of the screen.
        
        Args:
            screen_width (int): Width of the game screen
        """
        # Ensure paddle doesn't go past the left edge
        if self.rect.left < 0:
            self.rect.left = 0
            self.x = self.rect.centerx
            
        # Ensure paddle doesn't go past the right edge
        if self.rect.right > screen_width:
            self.rect.right = screen_width
            self.x = self.rect.centerx