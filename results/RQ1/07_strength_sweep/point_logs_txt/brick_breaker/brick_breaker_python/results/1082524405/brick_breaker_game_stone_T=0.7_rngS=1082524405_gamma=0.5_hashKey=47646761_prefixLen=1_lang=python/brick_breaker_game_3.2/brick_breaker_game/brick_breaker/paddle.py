"""
Paddle implementation for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game window.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the boundaries of the game window.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 8.0):
        """
        Initialize the Paddle with position, dimensions, and movement speed.
        
        Args:
            x (float): Initial x-coordinate of the paddle.
            y (float): Initial y-coordinate of the paddle.
            width (int): Width of the paddle (default: 80).
            height (int): Height of the paddle (default: 10).
            speed (float): Horizontal movement speed of the paddle (default: 8.0).
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        self._rect = pygame.Rect(x, y, width, height)

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangle representation of the paddle.
        
        Returns:
            pygame.Rect: Rectangle representing the paddle's position and size.
        """
        self._rect.x = int(self.x)
        self._rect.y = int(self.y)
        return self._rect

    def move(self, direction: str, screen_width: int) -> None:
        """
        Move the paddle horizontally within the screen boundaries.
        
        Args:
            direction (str): Direction to move ('left' or 'right').
            screen_width (int): Width of the game screen for boundary checking.
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Ensure paddle stays within screen bounds
        self.x = max(0, min(self.x, screen_width - self.width))