"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
boundary constraints, and position tracking within the game.
"""

import pygame
from typing import Union


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game window boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 10, speed: float = 8.0) -> None:
        """
        Initialize a new paddle.
        
        Args:
            x: Initial x-coordinate of the paddle center
            y: Initial y-coordinate of the paddle center
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle (default: 8.0)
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
        Get the bounding rectangle of the paddle.
        
        Returns:
            pygame.Rect representing the paddle's boundaries
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.x - self.width // 2,
                self.y - self.height // 2,
                self.width,
                self.height
            )
        return self._rect

    def move(self, direction: Union[int, float]) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed
        self._rect = None  # Invalidate cached rect

    def constrain_to_bounds(self, min_x: float, max_x: float) -> None:
        """
        Constrain the paddle's position to stay within horizontal boundaries.
        
        Args:
            min_x: Minimum allowed x-coordinate
            max_x: Maximum allowed x-coordinate
        """
        # Ensure paddle doesn't move outside the window horizontally
        self.x = max(min_x, min(max_x, self.x))
        self._rect = None  # Invalidate cached rect