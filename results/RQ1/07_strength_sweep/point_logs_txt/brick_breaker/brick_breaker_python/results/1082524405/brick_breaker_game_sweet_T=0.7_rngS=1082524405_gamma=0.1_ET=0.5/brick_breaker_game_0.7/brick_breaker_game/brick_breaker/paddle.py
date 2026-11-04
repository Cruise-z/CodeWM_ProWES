"""
Paddle module for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game window boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 6.0) -> None:
        """
        Initialize the Paddle with position, size, and movement speed.
        
        Args:
            x (float): Initial x-coordinate of the paddle's center
            y (float): Initial y-coordinate of the paddle's center
            width (int): Width of the paddle (default: 80)
            height (int): Height of the paddle (default: 10)
            speed (float): Movement speed of the paddle (default: 6.0)
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        self.speed = speed
        self._original_x = x

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally based on the given direction.
        
        Args:
            direction (int): Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.rect.x += direction * self.speed

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Ensure the paddle stays within the horizontal boundaries of the screen.
        
        Args:
            screen_width (int): Width of the game screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
        elif self.rect.right > screen_width:
            self.rect.right = screen_width

    def reset_position(self) -> None:
        """
        Reset the paddle to its original horizontal position.
        """
        self.rect.x = self._original_x - self.width // 2