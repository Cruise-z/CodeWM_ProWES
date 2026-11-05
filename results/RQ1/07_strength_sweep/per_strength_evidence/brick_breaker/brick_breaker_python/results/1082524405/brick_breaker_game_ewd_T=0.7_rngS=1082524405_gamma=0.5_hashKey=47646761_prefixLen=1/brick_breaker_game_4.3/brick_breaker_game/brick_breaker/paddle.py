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
    to prevent the ball from falling below it.
    """

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 10.0) -> None:
        """
        Initialize a new paddle.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 10.0)
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.speed: float = 8.0  # Movement speed

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: Integer indicating movement direction (-1 for left, 1 for right)
        """
        self.x += direction * self.speed

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the paddle.
        
        Returns:
            Tuple containing (x, y, width, height) representing the paddle's bounds
        """
        return (self.x, self.y, self.width, self.height)