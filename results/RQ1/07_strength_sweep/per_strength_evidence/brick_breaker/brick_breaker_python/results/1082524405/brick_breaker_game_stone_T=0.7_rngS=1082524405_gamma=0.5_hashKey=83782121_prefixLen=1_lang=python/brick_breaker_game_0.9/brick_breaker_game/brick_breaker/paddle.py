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
            x (float): Initial x-coordinate of the paddle.
            y (float): Initial y-coordinate of the paddle.
            width (float): Width of the paddle. Defaults to 100.0.
            height (float): Height of the paddle. Defaults to 15.0.
            speed (float): Movement speed of the paddle. Defaults to 8.0.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: str, max_x: float) -> None:
        """
        Move the paddle horizontally within game boundaries.
        
        Args:
            direction (str): Direction to move the paddle.
                           Should be 'left' or 'right'.
            max_x (float): Maximum x-coordinate allowed (right boundary).
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Ensure paddle stays within left boundary (x=0)
        if self.x < 0:
            self.x = 0
            
        # Ensure paddle stays within right boundary
        if self.x > max_x - self.width:
            self.x = max_x - self.width