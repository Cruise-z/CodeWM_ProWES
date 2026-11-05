"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary checking within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and moves horizontally
    within the game boundaries. It has position, dimensions, and speed attributes.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, 
                 height: float = 10.0, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle.
            y (float): Initial y-coordinate of the paddle.
            width (float): Width of the paddle (default: 80.0).
            height (float): Height of the paddle (default: 10.0).
            speed (float): Movement speed of the paddle (default: 8.0).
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
        Set the paddle's position.
        
        Args:
            x (float): New x-coordinate.
            y (float): New y-coordinate.
        """
        self.x = x
        self.y = y

    def get_dimensions(self) -> Tuple[float, float]:
        """
        Get the dimensions of the paddle.
        
        Returns:
            Tuple[float, float]: A tuple containing (width, height).
        """
        return (self.width, self.height)

    def set_dimensions(self, width: float, height: float) -> None:
        """
        Set the dimensions of the paddle.
        
        Args:
            width (float): New width for the paddle.
            height (float): New height for the paddle.
        """
        self.width = width
        self.height = height

    def get_speed(self) -> float:
        """
        Get the movement speed of the paddle.
        
        Returns:
            float: The speed of the paddle.
        """
        return self.speed

    def set_speed(self, speed: float) -> None:
        """
        Set the movement speed of the paddle.
        
        Args:
            speed (float): New speed for the paddle.
        """
        self.speed = speed

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.
        
        Returns:
            Tuple[float, float, float, float]: A tuple containing (left, top, right, bottom).
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)