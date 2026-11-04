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
    within the screen boundaries.
    """
    
    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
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
        self.x = x
        self.y = y
        self.speed = speed
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
    
    def move(self, direction: str, screen_width: int) -> None:
        """
        Move the paddle horizontally within screen boundaries.
        
        Args:
            direction: String indicating movement direction
                      ('left', 'right', or 'none')
            screen_width: Width of the game screen for boundary checking
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
        
        # Keep paddle within screen boundaries
        self.x = max(self.width // 2, min(screen_width - self.width // 2, self.x))
        
        # Update rect position
        self.rect.x = int(self.x - self.width // 2)
        self.rect.y = int(self.y - self.height // 2)