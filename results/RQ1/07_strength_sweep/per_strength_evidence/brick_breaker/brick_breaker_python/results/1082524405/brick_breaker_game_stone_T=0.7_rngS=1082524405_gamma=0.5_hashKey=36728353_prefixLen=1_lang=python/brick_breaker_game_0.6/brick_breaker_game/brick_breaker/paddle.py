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
    
    The paddle is controlled by the player and moves horizontally
    to prevent the ball from falling below it.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle's center.
            y (float): Initial y-coordinate of the paddle's center.
            width (int): Width of the paddle (default: 100).
            height (int): Height of the paddle (default: 15).
            speed (float): Movement speed of the paddle (default: 8.0).
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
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
            self._rect = pygame.Rect(
                self.x - self.width // 2,
                self.y - self.height // 2,
                self.width,
                self.height
            )
        return self._rect

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction (int): Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.x += self.speed * direction
        self._rect = None  # Invalidate cached rect

    def set_position(self, x: float, y: float) -> None:
        """
        Set the paddle's position directly.
        
        Args:
            x (float): New x-coordinate for the paddle.
            y (float): New y-coordinate for the paddle.
        """
        self.x = x
        self.y = y
        self._rect = None  # Invalidate cached rect

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the screen boundaries.
        
        Args:
            screen_width (int): Width of the game screen.
        """
        # Ensure paddle doesn't go beyond left edge
        if self.x - self.width // 2 < 0:
            self.x = self.width // 2
        # Ensure paddle doesn't go beyond right edge
        elif self.x + self.width // 2 > screen_width:
            self.x = screen_width - self.width // 2
        self._rect = None  # Invalidate cached rect