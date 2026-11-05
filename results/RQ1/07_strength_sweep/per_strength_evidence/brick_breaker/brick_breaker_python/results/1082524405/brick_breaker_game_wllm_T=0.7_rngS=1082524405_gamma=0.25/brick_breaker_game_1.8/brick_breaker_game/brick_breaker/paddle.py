"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can be moved horizontally
    to bounce the ball back toward the bricks.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 5.0  # Movement speed
        
    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed
        
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.
        
        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)