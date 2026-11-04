"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and moves horizontally
    to bounce the ball back towards the bricks.
    """

    def __init__(self, x: float, y: float, width: float = 100.0, 
                 height: float = 10.0, speed: float = 7.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle.
            y (float): Initial y-coordinate of the paddle.
            width (float): Width of the paddle (default: 100.0).
            height (float): Height of the paddle (default: 10.0).
            speed (float): Movement speed of the paddle (default: 7.0).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: int) -> None:
        """
        Move the paddle left or right.
        
        Args:
            direction (int): Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.x += direction * self.speed

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the paddle.
        
        Returns:
            Tuple[float, float]: A tuple containing (x, y) coordinates.
        """
        return (self.x, self.y)

    def set_position(self, x: float, y: float) -> None:
        """
        Set the position of the paddle.
        
        Args:
            x (float): New x-coordinate.
            y (float): New y-coordinate.
        """
        self.x = x
        self.y = y

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the paddle.
        
        Returns:
            Tuple[float, float, float, float]: A tuple containing (x, y, width, height).
        """
        return (self.x, self.y, self.width, self.height)

    def get_center(self) -> Tuple[float, float]:
        """
        Get the center position of the paddle.
        
        Returns:
            Tuple[float, float]: A tuple containing (center_x, center_y) coordinates.
        """
        center_x = self.x + self.width / 2
        center_y = self.y + self.height / 2
        return (center_x, center_y)