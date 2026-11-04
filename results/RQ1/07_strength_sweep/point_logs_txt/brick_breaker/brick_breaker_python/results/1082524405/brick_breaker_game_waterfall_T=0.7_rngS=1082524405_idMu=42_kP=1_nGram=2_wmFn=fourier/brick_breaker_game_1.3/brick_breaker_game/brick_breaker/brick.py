"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction behavior within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score
    when broken.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, 
                 height: float = 20.0, hit_points: int = 1):
        """
        Initialize a new Brick instance.
        
        Args:
            x (float): Initial x-coordinate of the brick.
            y (float): Initial y-coordinate of the brick.
            width (float): Width of the brick (default: 80.0).
            height (float): Height of the brick (default: 20.0).
            hit_points (int): Number of hits required to destroy the brick (default: 1).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.hit_points = hit_points
        self.is_destroyed = False

    def destroy(self) -> bool:
        """
        Attempt to destroy the brick by reducing its hit points.
        
        Returns:
            bool: True if the brick was destroyed, False otherwise.
        """
        if not self.is_destroyed:
            self.hit_points -= 1
            if self.hit_points <= 0:
                self.is_destroyed = True
                return True
        return False

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the brick.
        
        Returns:
            Tuple[float, float]: A tuple containing (x, y) coordinates.
        """
        return (self.x, self.y)

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the brick.
        
        Returns:
            Tuple[float, float, float, float]: A tuple containing (x, y, width, height).
        """
        return (self.x, self.y, self.width, self.height)

    def is_collidable(self) -> bool:
        """
        Check if the brick can still be collided with.
        
        Returns:
            bool: True if the brick is not destroyed, False otherwise.
        """
        return not self.is_destroyed

    def reset(self) -> None:
        """
        Reset the brick to its initial state.
        
        This method restores the brick's hit points and marks it as not destroyed.
        """
        self.hit_points = 1
        self.is_destroyed = False