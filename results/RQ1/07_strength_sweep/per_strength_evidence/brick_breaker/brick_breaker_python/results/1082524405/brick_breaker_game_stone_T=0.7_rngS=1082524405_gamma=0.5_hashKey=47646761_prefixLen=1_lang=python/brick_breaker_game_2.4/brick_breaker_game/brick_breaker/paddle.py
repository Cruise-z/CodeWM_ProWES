"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and moves horizontally
    to prevent the ball from falling below it.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle.
            y (float): Initial y-coordinate of the paddle.
            width (int): Width of the paddle (default: 100).
            height (int): Height of the paddle (default: 15).
            speed (float): Movement speed of the paddle (default: 8.0).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self.color = (255, 255, 255)  # White color

    def move(self, direction: str, screen_width: int) -> None:
        """
        Move the paddle horizontally within screen boundaries.
        
        Args:
            direction (str): Direction of movement - 'left' or 'right'.
            screen_width (int): Width of the game screen.
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Keep paddle within screen bounds
        if self.x < 0:
            self.x = 0
        if self.x + self.width > screen_width:
            self.x = screen_width - self.width

    @property
    def rect(self) -> Tuple[int, int, int, int]:
        """
        Get the paddle's rectangle representation for collision detection.
        
        Returns:
            Tuple[int, int, int, int]: (x, y, width, height) representing
            the paddle's bounding box.
        """
        return (int(self.x), int(self.y), self.width, self.height)