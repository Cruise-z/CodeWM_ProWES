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
    
    The paddle is controlled by the player and can move horizontally
    within the game window boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 6.0) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle in pixels per frame (default: 6.0)
        """
        self.width = width
        self.height = height
        self.position = pygame.math.Vector2(x, y)
        self.speed = speed
        self._rect = pygame.Rect(x, y, width, height)

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the bounding rectangle of the paddle.
        
        Returns:
            pygame.Rect representing the paddle's position and size
        """
        return self._rect

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.position.x += direction * self.speed
        self._rect.x = int(self.position.x)

    def clamp_to_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the horizontal screen boundaries.
        
        Args:
            screen_width: Width of the game screen
        """
        # Ensure paddle doesn't go beyond left edge
        if self._rect.left < 0:
            self._rect.left = 0
            self.position.x = float(self._rect.left)
        
        # Ensure paddle doesn't go beyond right edge
        if self._rect.right > screen_width:
            self._rect.right = screen_width
            self.position.x = float(self._rect.left)