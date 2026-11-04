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

    def __init__(self, x: float, y: float, width: float = 100.0, 
                 height: float = 15.0, speed: float = 8.0) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle.
            y (float): Initial y-coordinate of the paddle.
            width (float): Width of the paddle (default: 100.0).
            height (float): Height of the paddle (default: 15.0).
            speed (float): Speed of the paddle movement (default: 8.0).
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
            direction (int): Movement direction (-1 for left, 1 for right, 0 for no move).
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
        Set the paddle's position directly.
        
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
            Tuple[float, float, float, float]: A tuple containing (left, top, right, bottom).
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)
        
    def clamp_to_bounds(self, min_x: float, max_x: float) -> None:
        """
        Keep the paddle within horizontal boundaries.
        
        Args:
            min_x (float): Minimum allowed x-coordinate.
            max_x (float): Maximum allowed x-coordinate.
        """
        if self.x < min_x:
            self.x = min_x
        elif self.x + self.width > max_x:
            self.x = max_x - self.width