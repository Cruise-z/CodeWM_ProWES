"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle's top-left corner
            y (float): Initial y-coordinate of the paddle's top-left corner
            width (float): Width of the paddle, defaults to 80.0
            height (float): Height of the paddle, defaults to 10.0
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 5.0
        
    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction (int): Movement direction; -1 for left, 1 for right, 0 for no movement
        """
        self.x += direction * self.speed
        
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the paddle.
        
        Returns:
            Tuple[float, float]: A tuple containing (x, y) coordinates of the paddle's top-left corner
        """
        return (self.x, self.y)
        
    def set_position(self, x: float, y: float) -> None:
        """
        Set the position of the paddle.
        
        Args:
            x (float): New x-coordinate for the paddle's top-left corner
            y (float): New y-coordinate for the paddle's top-left corner
        """
        self.x = x
        self.y = y
        
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.
        
        Returns:
            Tuple[float, float, float, float]: A tuple containing (x, y, width, height)
        """
        return (self.x, self.y, self.width, self.height)
        
    def set_speed(self, speed: float) -> None:
        """
        Set the movement speed of the paddle.
        
        Args:
            speed (float): New speed value for the paddle
        """
        self.speed = speed