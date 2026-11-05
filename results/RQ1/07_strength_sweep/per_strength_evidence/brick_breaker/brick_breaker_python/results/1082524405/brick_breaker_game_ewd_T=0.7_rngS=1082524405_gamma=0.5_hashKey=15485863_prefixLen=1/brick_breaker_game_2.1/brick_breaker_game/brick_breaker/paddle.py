"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the screen boundaries.
    """
    
    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: int = 8):
        """
        Initialize the paddle with position, size, and movement speed.
        
        Args:
            x: Initial x-coordinate of the paddle center
            y: Initial y-coordinate of the paddle center
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle in pixels per frame (default: 8)
        """
        self.width = width
        self.height = height
        self.speed = speed
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        
    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: -1 for left, 1 for right, 0 for no movement
        """
        self.rect.x += direction * self.speed
        
    def get_center(self) -> Tuple[float, float]:
        """
        Get the center coordinates of the paddle.
        
        Returns:
            Tuple of (x, y) center coordinates
        """
        return (self.rect.centerx, self.rect.centery)
        
    def set_position(self, x: float, y: float) -> None:
        """
        Set the paddle's position.
        
        Args:
            x: New x-coordinate for the paddle center
            y: New y-coordinate for the paddle center
        """
        self.rect.x = x - self.width // 2
        self.rect.y = y - self.height // 2
        
    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the screen boundaries.
        
        Args:
            screen_width: Width of the screen to constrain within
        """
        if self.rect.left < 0:
            self.rect.left = 0
        elif self.rect.right > screen_width:
            self.rect.right = screen_width