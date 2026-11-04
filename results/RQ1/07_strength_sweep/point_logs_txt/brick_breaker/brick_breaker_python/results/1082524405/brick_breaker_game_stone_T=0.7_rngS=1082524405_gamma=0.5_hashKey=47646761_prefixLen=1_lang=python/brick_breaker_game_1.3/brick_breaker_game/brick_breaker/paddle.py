"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 10.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 10.0)
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.speed: float = 8.0  # Movement speed

    def move(self, direction: str, max_x: float) -> None:
        """
        Move the paddle horizontally within game boundaries.
        
        Args:
            direction: The direction to move - 'left' or 'right'
            max_x: The maximum x-coordinate allowed (right boundary)
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Ensure paddle stays within horizontal boundaries
        self.x = max(0, min(self.x, max_x - self.width))