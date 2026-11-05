"""
Paddle module for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

from typing import Union


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the screen boundaries.
    """
    
    def __init__(self, x: float, y: float, width: float = 80.0,
                 height: float = 10.0, speed: float = 5.0) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 80.0)
            height: Height of the paddle (default: 10.0)
            speed: Movement speed of the paddle (default: 5.0)
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.speed: float = speed
    
    def move(self, direction: Union[int, float]) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no move)
        """
        self.x += self.speed * direction
    
    def get_bounds(self) -> tuple:
        """
        Get the bounding box coordinates of the paddle.
        
        Returns:
            Tuple of (left, right, top, bottom) coordinates
        """
        left = self.x
        right = self.x + self.width
        top = self.y
        bottom = self.y + self.height
        
        return (left, right, top, bottom)