"""
Paddle implementation for the Brick Breaker game.

This module contains the Paddle class which handles the paddle's movement,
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

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 8.0):
        """
        Initialize the Paddle with starting position and movement properties.
        
        Args:
            x: Initial x-coordinate of the paddle's center
            y: Initial y-coordinate of the paddle's center
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        self._rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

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
        self.x = max(self.width // 2, min(screen_width - self.width // 2, self.x))
        
        # Update rectangle position
        self._rect.x = int(self.x - self.width // 2)
        self._rect.y = int(self.y - self.height // 2)

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the paddle's rectangle representation.
        
        Returns:
            pygame.Rect: Rectangle representing the paddle's position and size
        """
        return self._rect

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the paddle's position to specified coordinates.
        
        Args:
            x: New x-coordinate for the paddle
            y: New y-coordinate for the paddle
        """
        self.x = x
        self.y = y
        self._rect.x = int(x - self.width // 2)
        self._rect.y = int(y - self.height // 2)