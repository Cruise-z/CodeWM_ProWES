"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which represents the player-controlled
paddle at the bottom of the screen.
"""

import pygame
from typing import Optional


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can be moved horizontally
    to bounce the ball back toward the bricks.
    """

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize the paddle with position and dimensions.
        
        Args:
            x: Initial x coordinate of the paddle
            y: Initial y coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for none)
        """
        self.x += direction * self.speed
        
        # Keep paddle within screen boundaries
        # Assuming screen width is 800 (this would typically come from game config)
        screen_width = 800
        if self.x < 0:
            self.x = 0
        elif self.x > screen_width - self.width:
            self.x = screen_width - self.width

    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representation of the paddle.
        
        Returns:
            A pygame.Rect object representing the paddle's bounds
        """
        return pygame.Rect(self.x, self.y, self.width, self.height)