"""
Paddle entity for the brick breaker game.

This module defines the Paddle class responsible for managing the paddle's
position, movement, and boundary constraints within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game window boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize the paddle with position, size, and movement speed.
        
        Args:
            x (float): Initial x-coordinate of the paddle's center
            y (float): Initial y-coordinate of the paddle's center
            width (int): Width of the paddle (default: 100)
            height (int): Height of the paddle (default: 15)
            speed (float): Horizontal movement speed (default: 8.0)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        self._rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular bounding box of the paddle.
        
        Returns:
            pygame.Rect: The rectangle representing the paddle's position and size
        """
        return self._rect

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally based on the given direction.
        
        Args:
            direction (int): Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += self.speed * direction
        self._rect.x = int(self.x - self.width // 2)

    def set_position(self, x: float) -> None:
        """
        Set the paddle's x-coordinate directly.
        
        Args:
            x (float): New x-coordinate for the paddle
        """
        self.x = x
        self._rect.x = int(self.x - self.width // 2)