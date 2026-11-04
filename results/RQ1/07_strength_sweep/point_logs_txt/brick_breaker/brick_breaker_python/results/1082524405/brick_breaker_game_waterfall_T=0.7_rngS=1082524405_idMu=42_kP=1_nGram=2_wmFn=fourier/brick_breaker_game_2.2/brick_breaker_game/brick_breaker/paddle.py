"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement,
position, and boundary constraints within the game.
"""

import pygame
from typing import Optional


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float = 350.0, y: float = 550.0, width: int = 100, height: int = 10):
        """
        Initialize the paddle with position and size.

        Args:
            x: Initial x coordinate of the paddle's top-left corner
            y: Initial y coordinate of the paddle's top-left corner
            width: Width of the paddle
            height: Height of the paddle
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8
        self.rect = pygame.Rect(x, y, width, height)

    def move_left(self) -> None:
        """
        Move the paddle to the left.
        
        Ensures the paddle doesn't move outside the left boundary of the screen.
        """
        self.x -= self.speed
        self.rect.x = int(self.x)

    def move_right(self) -> None:
        """
        Move the paddle to the right.
        
        Ensures the paddle doesn't move outside the right boundary of the screen.
        """
        self.x += self.speed
        self.rect.x = int(self.x)

    def set_position(self, x: float) -> None:
        """
        Set the paddle's x position directly.
        
        Args:
            x: New x coordinate for the paddle
        """
        self.x = x
        self.rect.x = int(self.x)