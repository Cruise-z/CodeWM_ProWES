"""
Paddle implementation for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the screen boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize the Paddle with starting position and dimensions.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self._rect = pygame.Rect(x, y, width, height)

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangle representation of the paddle.
        
        Returns:
            pygame.Rect: Rectangle representing the paddle's bounds
        """
        return self._rect

    def move(self, direction: str, screen_width: int) -> None:
        """
        Move the paddle horizontally within screen bounds.
        
        Args:
            direction: String indicating movement direction ('left' or 'right')
            screen_width: Width of the game screen for boundary checking
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Keep paddle within screen bounds
        self.x = max(0, min(self.x, screen_width - self.width))
        self._rect.x = int(self.x)