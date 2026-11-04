"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and moves horizontally
    within the game window boundaries. It has a position, width, height,
    and speed.
    """

    def __init__(self, x: float, y: float, width: float = 100.0, 
                 height: float = 15.0, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle center.
            y (float): Initial y-coordinate of the paddle center.
            width (float): Width of the paddle. Defaults to 100.0.
            height (float): Height of the paddle. Defaults to 15.0.
            speed (float): Movement speed of the paddle. Defaults to 8.0.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: str, screen_width: float) -> None:
        """
        Move the paddle horizontally within screen bounds.
        
        Args:
            direction (str): Movement direction, either 'left' or 'right'.
            screen_width (float): Width of the game screen for boundary checking.
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Keep paddle within screen bounds
        if self.x < self.width / 2:
            self.x = self.width / 2
        elif self.x > screen_width - self.width / 2:
            self.x = screen_width - self.width / 2