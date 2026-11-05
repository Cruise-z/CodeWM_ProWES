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
    within the screen boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's center
            y: Initial y-coordinate of the paddle's center
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.speed = speed
        self._rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the paddle's rectangle representation.
        
        Returns:
            pygame.Rect: Rectangle representing the paddle's position and size
        """
        return self._rect

    def move(self, direction: str) -> None:
        """
        Move the paddle horizontally in the specified direction.
        
        Args:
            direction: String indicating movement direction ('left' or 'right')
        """
        if direction == 'left':
            self._rect.x -= self.speed
        elif direction == 'right':
            self._rect.x += self.speed

    def clamp_to_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the screen boundaries.
        
        Args:
            screen_width: Width of the screen to constrain within
        """
        if self._rect.left < 0:
            self._rect.left = 0
        if self._rect.right > screen_width:
            self._rect.right = screen_width