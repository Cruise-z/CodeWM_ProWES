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
    
    The paddle is controlled by the player and moves horizontally
    to prevent the ball from falling below it.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15,
                 speed: float = 8.0, color: Tuple[int, int, int] = (255, 255, 255)):
        """
        Initialize the paddle with position, size, and movement properties.
        
        Args:
            x: Initial x-coordinate of the paddle's center
            y: Initial y-coordinate of the paddle's center
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
            speed: Movement speed of the paddle (default: 8.0)
            color: RGB color tuple (default: white)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self.color = color
        
        # Create a rectangle for collision detection
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def move(self, direction: str, screen_width: int) -> None:
        """
        Move the paddle left or right within screen bounds.
        
        Args:
            direction: String indicating movement direction ('left' or 'right')
            screen_width: Width of the game screen for boundary checking
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Keep paddle within screen boundaries
        self.x = max(self.width // 2, min(self.x, screen_width - self.width // 2))
        
        # Update the rectangle position to match the paddle's center
        self.rect.x = int(self.x - self.width // 2)
        self.rect.y = int(self.y - self.height // 2)