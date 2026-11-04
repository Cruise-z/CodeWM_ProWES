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
    to prevent the ball from falling below the screen.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 8.0) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's center
            y: Initial y-coordinate of the paddle's center
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.speed = speed
        self.reset_position(x, y)

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the paddle's position to the specified coordinates.
        
        Args:
            x: New x-coordinate for the paddle's center
            y: New y-coordinate for the paddle's center
        """
        self.x = x
        self.y = y
        self.rect = pygame.Rect(x - self.width // 2, y - self.height // 2, self.width, self.height)

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally based on the given direction.
        
        Args:
            direction: -1 for left, 1 for right, 0 for no movement
        """
        self.x += direction * self.speed
        self.rect.x = int(self.x - self.width // 2)

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the paddle.
        
        Returns:
            A tuple containing (x, y) coordinates of the paddle's center
        """
        return (self.x, self.y)