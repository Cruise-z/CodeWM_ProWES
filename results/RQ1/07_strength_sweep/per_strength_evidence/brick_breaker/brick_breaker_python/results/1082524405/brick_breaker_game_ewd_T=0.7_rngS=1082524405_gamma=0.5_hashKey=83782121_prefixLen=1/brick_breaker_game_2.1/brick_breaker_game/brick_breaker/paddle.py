"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can be moved horizontally
    to bounce the ball back to the bricks.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0) -> None:
        """
        Initialize the paddle with position, size, and movement speed.
        
        Args:
            x: Initial x-coordinate of the paddle center
            y: Initial y-coordinate of the paddle center
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        self.speed = speed

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally based on direction.
        
        Args:
            direction: -1 for left, 1 for right, 0 for no movement
        """
        self.rect.x += direction * self.speed

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Ensure the paddle stays within the screen boundaries.
        
        Args:
            screen_width: Width of the game screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
        elif self.rect.right > screen_width:
            self.rect.right = screen_width