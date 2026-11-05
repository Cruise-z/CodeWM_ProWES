"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary checking within the game.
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
            speed: Horizontal movement speed (pixels per frame)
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
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += self.speed * direction

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the paddle.
        
        Returns:
            A tuple containing (x, y) coordinates of the paddle's top-left corner
        """
        return (self.x, self.y)

    def get_bounding_box(self) -> Tuple[float, float, float, float]:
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

    def set_bounds(self, min_x: float, max_x: float) -> None:
        """
        Set the horizontal movement boundaries for the paddle.
        
        Args:
            min_x: Minimum x coordinate (left boundary)
            max_x: Maximum x coordinate (right boundary)
        """
        self.min_x = min_x
        self.max_x = max_x

    def constrain_to_bounds(self) -> None:
        """
        Constrain the paddle's position to its allowed horizontal bounds.
        """
        if self.x < self.min_x:
            self.x = self.min_x
        elif self.x > self.max_x:
            self.x = self.max_x