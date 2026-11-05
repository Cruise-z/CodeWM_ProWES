"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and moves horizontally
    to prevent the ball from falling below it. It has a position,
    size, and movement capabilities.
    """

    def __init__(self, x: float, y: float, width: int, height: int) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle rectangle
            height: Height of the paddle rectangle
        """
        self._rect = pygame.Rect(x, y, width, height)
        self._width = width
        self._height = height
        self._speed = 8  # Movement speed in pixels per frame

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the paddle's rectangle representation.
        
        Returns:
            A pygame.Rect object representing the paddle's position and size
        """
        return self._rect

    def move(self, delta_x: float) -> None:
        """
        Move the paddle horizontally by the specified amount.
        
        Args:
            delta_x: Amount to move the paddle horizontally (positive = right, negative = left)
        """
        # Calculate new position
        new_x = self._rect.x + delta_x
        
        # Ensure paddle stays within screen boundaries (assuming screen width is 800)
        screen_width = 800
        if new_x < 0:
            new_x = 0
        elif new_x > screen_width - self._width:
            new_x = screen_width - self._width
            
        # Update position
        self._rect.x = new_x