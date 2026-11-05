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
    to prevent the ball from falling below the screen.
    """
    
    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 6.0):
        """
        Initialize the paddle with position, size, and movement speed.
        
        Args:
            x (float): Initial x-coordinate of the paddle center
            y (float): Initial y-coordinate of the paddle center
            width (int): Width of the paddle (default: 80)
            height (int): Height of the paddle (default: 10)
            speed (float): Movement speed of the paddle (default: 6.0)
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        self.speed = speed
        
    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally based on the given direction.
        
        Args:
            direction (int): Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.rect.x += direction * self.speed
        
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current center position of the paddle.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the paddle center
        """
        return (self.rect.centerx, self.rect.centery)
        
    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the horizontal boundaries of the screen.
        
        Args:
            screen_width (int): The width of the game screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
        elif self.rect.right > screen_width:
            self.rect.right = screen_width