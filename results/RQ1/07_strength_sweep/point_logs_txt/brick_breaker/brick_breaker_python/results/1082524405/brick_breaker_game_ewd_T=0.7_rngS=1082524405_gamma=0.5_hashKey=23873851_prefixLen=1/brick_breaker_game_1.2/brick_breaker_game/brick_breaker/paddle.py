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
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10,
                 speed: float = 8.0) -> None:
        """
        Initialize the paddle with starting position and dimensions.
        
        Args:
            x: Initial x-coordinate of the paddle's center
            y: Initial y-coordinate of the paddle's center
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Horizontal movement speed (default: 8.0)
        """
        self.width = width
        self.height = height
        self.speed = speed
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def move(self, direction: str) -> None:
        """
        Move the paddle horizontally in the specified direction.
        
        Args:
            direction: Either 'left' or 'right'
        """
        if direction == 'left':
            self.rect.x -= self.speed
        elif direction == 'right':
            self.rect.x += self.speed

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Ensure the paddle stays within the horizontal screen boundaries.
        
        Args:
            screen_width: Width of the game screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width