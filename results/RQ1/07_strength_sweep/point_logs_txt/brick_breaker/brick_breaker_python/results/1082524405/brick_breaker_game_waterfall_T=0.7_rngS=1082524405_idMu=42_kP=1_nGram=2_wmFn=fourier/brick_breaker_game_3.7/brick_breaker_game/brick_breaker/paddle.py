"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: float, height: float, speed: float = 8.0) -> None:
        """
        Initialize a new paddle.
        
        Args:
            x: Initial x coordinate of the paddle's top-left corner
            y: Initial y coordinate of the paddle's top-left corner
            width: Width of the paddle
            height: Height of the paddle
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        
    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: -1 for left, 1 for right, 0 for no movement
        """
        self.x += direction * self.speed
        
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the paddle.
        
        Returns:
            A tuple containing (x, y) coordinates of the paddle's top-left corner
        """
        return (self.x, self.y)
        
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the paddle.
        
        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)
        
    def set_position(self, x: float, y: float) -> None:
        """
        Set the position of the paddle.
        
        Args:
            x: New x coordinate of the paddle's top-left corner
            y: New y coordinate of the paddle's top-left corner
        """
        self.x = x
        self.y = y
        
    def get_center(self) -> Tuple[float, float]:
        """
        Get the center position of the paddle.
        
        Returns:
            A tuple containing (center_x, center_y) coordinates
        """
        center_x = self.x + self.width / 2
        center_y = self.y + self.height / 2
        return (center_x, center_y)