"""
Paddle module for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

import pygame
from typing import Union


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and moves horizontally
    to prevent the ball from falling below it.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle center
            y: Initial y-coordinate of the paddle center
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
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
            pygame.Rect representing the paddle's bounding box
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

    def clamp_to_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the screen boundaries.
        
        Args:
            screen_width: Width of the game screen
        """
        # Calculate the left and right edges of the paddle
        left_edge = self.x - self.width // 2
        right_edge = self.x + self.width // 2
        
        # Clamp left edge to screen boundary
        if left_edge < 0:
            self.x = self.width // 2
            
        # Clamp right edge to screen boundary
        if right_edge > screen_width:
            self.x = screen_width - self.width // 2
            
        self._rect = None  # Invalidate cached rect

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the paddle's position to specified coordinates.
        
        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y
        self._rect = None  # Invalidate cached rect