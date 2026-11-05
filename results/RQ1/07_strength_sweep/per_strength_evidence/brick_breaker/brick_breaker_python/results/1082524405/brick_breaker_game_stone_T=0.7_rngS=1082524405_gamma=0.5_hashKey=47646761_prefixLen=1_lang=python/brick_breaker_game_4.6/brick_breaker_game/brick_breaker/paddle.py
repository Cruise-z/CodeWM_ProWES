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
    to prevent the ball from falling below it.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.speed = speed
        self._rect = pygame.Rect(x, y, width, height)

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangle representing the paddle's position and size.
        
        Returns:
            pygame.Rect: Rectangle describing the paddle's bounds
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
            self._rect.x -= self.speed
        elif direction == 'right':
            self._rect.x += self.speed
            
        # Ensure paddle stays within screen bounds
        if self._rect.left < 0:
            self._rect.left = 0
        if self._rect.right > screen_width:
            self._rect.right = screen_width