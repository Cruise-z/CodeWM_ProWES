"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 20.0, speed: float = 5.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 20.0)
            speed: Movement speed of the paddle (default: 5.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: str) -> None:
        """
        Move the paddle left or right.
        
        Args:
            direction: String indicating movement direction
                      ('left' or 'right')
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.
        
        Returns:
            Tuple of (x_min, y_min, x_max, y_max) representing the paddle's bounds
        """
        x_min = self.x
        y_min = self.y
        x_max = self.x + self.width
        y_max = self.y + self.height
        
        return (x_min, y_min, x_max, y_max)