"""
Paddle entity for the brick breaker game.

This module defines the Paddle class responsible for handling
paddle movement and boundary constraints within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game window boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize the paddle with starting position and movement properties.
        
        Args:
            x: Initial x-coordinate of the paddle center
            y: Initial y-coordinate of the paddle center
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
            speed: Movement speed of the paddle (default: 8.0)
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
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += self.speed * direction
        self.rect.x = int(self.x - self.width // 2)

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the horizontal boundaries of the screen.
        
        Args:
            screen_width: Width of the game screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
            self.x = self.rect.centerx
        elif self.rect.right > screen_width:
            self.rect.right = screen_width
            self.x = self.rect.centerx