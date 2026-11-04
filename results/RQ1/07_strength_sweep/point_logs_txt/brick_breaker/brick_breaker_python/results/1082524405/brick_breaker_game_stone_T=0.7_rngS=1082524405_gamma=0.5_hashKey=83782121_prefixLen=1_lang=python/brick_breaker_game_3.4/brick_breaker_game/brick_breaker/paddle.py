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
    to bounce the ball back to the bricks.
    """

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 15.0, speed: float = 7.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle.
            y (float): Initial y-coordinate of the paddle.
            width (float): Width of the paddle. Defaults to 100.0.
            height (float): Height of the paddle. Defaults to 15.0.
            speed (float): Speed of the paddle movement. Defaults to 7.0.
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
            direction (int): Movement direction. 1 for right, -1 for left, 0 for no movement.
        """
        self.x += self.speed * direction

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
        Get the bounding box coordinates of the paddle.
        
        Returns:
            Tuple[float, float, float, float]: A tuple containing (left, top, right, bottom) coordinates.
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def get_width(self) -> float:
        """
        Get the width of the paddle.
        
        Returns:
            float: The width of the paddle.
        """
        return self.width

    def get_height(self) -> float:
        """
        Get the height of the paddle.
        
        Returns:
            float: The height of the paddle.
        """
        return self.height

    def set_width(self, width: float) -> None:
        """
        Set the width of the paddle.
        
        Args:
            width (float): New width value.
        """
        self.width = width

    def set_height(self, height: float) -> None:
        """
        Set the height of the paddle.
        
        Args:
            height (float): New height value.
        """
        self.height = height

    def set_speed(self, speed: float) -> None:
        """
        Set the speed of the paddle.
        
        Args:
            speed (float): New speed value.
        """
        self.speed = speed