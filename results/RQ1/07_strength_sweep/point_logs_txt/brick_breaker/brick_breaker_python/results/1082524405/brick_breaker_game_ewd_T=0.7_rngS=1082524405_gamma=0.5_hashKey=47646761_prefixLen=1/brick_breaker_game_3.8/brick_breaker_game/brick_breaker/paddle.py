"""
Paddle module for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
boundary constraints, and position tracking.
"""

from typing import Optional


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game window boundaries.
    """

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 20.0) -> None:
        """
        Initialize a new paddle.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 20.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8.0  # Movement speed

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed

    def constrain_to_bounds(self, min_x: float, max_x: float) -> None:
        """
        Constrain the paddle's position within horizontal boundaries.
        
        Args:
            min_x: Minimum allowed x-coordinate
            max_x: Maximum allowed x-coordinate
        """
        self.x = max(min_x, min(self.x, max_x))