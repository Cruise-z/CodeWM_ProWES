"""
Paddle module for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    to prevent the ball from falling below the screen.
    """
    
    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 10.0, speed: float = 5.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 10.0)
            speed: Movement speed of the paddle (default: 5.0)
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.speed: float = speed
        
    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += self.speed * direction
        
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the paddle.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        
        return (left, top, right, bottom)