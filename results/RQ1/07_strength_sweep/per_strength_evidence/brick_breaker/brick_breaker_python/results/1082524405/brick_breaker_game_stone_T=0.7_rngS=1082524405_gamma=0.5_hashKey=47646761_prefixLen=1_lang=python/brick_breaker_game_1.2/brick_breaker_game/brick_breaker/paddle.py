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

    def __init__(self, x: int, y: int, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize the paddle with position, size, and movement speed.
        
        Args:
            x (int): Initial x-coordinate of the paddle.
            y (int): Initial y-coordinate of the paddle.
            width (int): Width of the paddle (default: 100).
            height (int): Height of the paddle (default: 15).
            speed (float): Movement speed of the paddle (default: 8.0).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular representation of the paddle.
        
        Returns:
            pygame.Rect: Rectangle representing the paddle's position and size.
        """
        if self._rect is None:
            self._rect = pygame.Rect(self.x, self.y, self.width, self.height)
        return self._rect

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally based on the direction.
        
        Args:
            direction (int): Direction to move (-1 for left, 1 for right, 0 for no move).
        """
        self.x += self.speed * direction
        self._rect = None  # Invalidate cached rect

    def clamp_to_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the horizontal screen boundaries.
        
        Args:
            screen_width (int): Width of the game screen.
        """
        self.x = max(0, min(self.x, screen_width - self.width))
        self._rect = None  # Invalidate cached rect