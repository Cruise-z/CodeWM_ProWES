"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which represents the player's paddle
and handles its movement and boundary constraints.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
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
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed
        
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the paddle.
        
        Returns:
            A tuple containing (x, y, width, height) representing the paddle's bounds
        """
        return (self.x, self.y, self.width, self.height)