"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize the paddle with starting position and movement properties.
        
        Args:
            x: Starting x-coordinate of the paddle
            y: Starting y-coordinate of the paddle
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += self.speed * direction
        self.rect.x = int(self.x)

    def set_position(self, x: float, y: float) -> None:
        """
        Set the paddle to a specific position.
        
        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y
        self.rect.x = int(x)
        self.rect.y = int(y)

    def get_center_x(self) -> float:
        """
        Get the x-coordinate of the paddle's center.
        
        Returns:
            float: The x-coordinate of the paddle's center
        """
        return self.x + self.width / 2

    def clamp_to_bounds(self, min_x: float, max_x: float) -> None:
        """
        Keep the paddle within the specified horizontal bounds.
        
        Args:
            min_x: Minimum allowed x-coordinate
            max_x: Maximum allowed x-coordinate
        """
        self.x = max(min_x, min(self.x, max_x))
        self.rect.x = int(self.x)