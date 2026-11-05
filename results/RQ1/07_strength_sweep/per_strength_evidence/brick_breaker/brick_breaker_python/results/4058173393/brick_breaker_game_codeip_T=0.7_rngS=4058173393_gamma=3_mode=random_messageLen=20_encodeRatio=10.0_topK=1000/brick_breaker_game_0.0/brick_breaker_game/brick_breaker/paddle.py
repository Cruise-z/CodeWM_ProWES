"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which represents the player-controlled
paddle at the bottom of the screen.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    to prevent the ball from falling off the screen.
    """
    
    def __init__(self, x: int, y: int, width: int = 80, height: int = 10, speed: float = 8.0) -> None:
        """
        Initialize the paddle with position, size, and movement speed.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x, y, width, height)
        self.speed = speed
        
    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.rect.x += direction * self.speed
        
    def set_position(self, x: int, y: int) -> None:
        """
        Set the paddle's position directly.
        
        Args:
            x: New x-coordinate for the paddle's top-left corner
            y: New y-coordinate for the paddle's top-left corner
        """
        self.rect.x = x
        self.rect.y = y
        
    def get_center(self) -> Tuple[int, int]:
        """
        Get the center coordinates of the paddle.
        
        Returns:
            A tuple containing the x and y coordinates of the paddle's center
        """
        return (self.rect.centerx, self.rect.centery)
        
    def clamp_to_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the screen boundaries.
        
        Args:
            screen_width: Width of the game screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width