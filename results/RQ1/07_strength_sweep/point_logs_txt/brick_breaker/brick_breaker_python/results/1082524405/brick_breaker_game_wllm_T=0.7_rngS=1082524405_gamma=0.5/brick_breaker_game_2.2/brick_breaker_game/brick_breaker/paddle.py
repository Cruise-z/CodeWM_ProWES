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
    to bounce the ball back toward the bricks.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 6.0) -> None:
        """
        Initialize the paddle with position, size, and movement speed.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle (default: 6.0)
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x, y, width, height)
        self.speed = speed
        self._original_speed = speed

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally based on the given direction.
        
        Args:
            direction: -1 for left, 1 for right, 0 for no movement
        """
        self.rect.x += direction * self.speed

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Ensure the paddle stays within the screen boundaries.
        
        Args:
            screen_width: Width of the game screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the paddle to a new position.
        
        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.rect.x = x
        self.rect.y = y
        self.speed = self._original_speed