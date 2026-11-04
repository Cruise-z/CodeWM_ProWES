"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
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
        self.speed = 5.0  # Movement speed
        
    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction (int): Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed
        
    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the paddle's bounding rectangle for collision detection.
        
        Returns:
            Tuple[float, float, float, float]: (x, y, width, height) 
            representing the paddle's bounding box
        """
        return (self.x, self.y, self.width, self.height)
        
    def set_position(self, x: float, y: float) -> None:
        """
        Set the paddle's position to specified coordinates.
        
        Args:
            x (float): New x-coordinate for the paddle
            y (float): New y-coordinate for the paddle
        """
        self.x = x
        self.y = y
        
    def constrain_to_bounds(self, min_x: float, max_x: float, min_y: float, max_y: float) -> None:
        """
        Constrain the paddle's position within the game boundaries.
        
        Args:
            min_x (float): Minimum allowed x-coordinate
            max_x (float): Maximum allowed x-coordinate
            min_y (float): Minimum allowed y-coordinate
            max_y (float): Maximum allowed y-coordinate
        """
        self.x = max(min_x, min(self.x, max_x - self.width))
        self.y = max(min_y, min(self.y, max_y - self.height))