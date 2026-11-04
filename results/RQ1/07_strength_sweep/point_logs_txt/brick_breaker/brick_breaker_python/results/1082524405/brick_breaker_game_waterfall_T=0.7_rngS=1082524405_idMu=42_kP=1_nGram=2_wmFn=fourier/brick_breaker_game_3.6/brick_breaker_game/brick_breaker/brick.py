"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state
and destruction within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float, height: float, points: int = 10) -> None:
        """
        Initialize a new brick.
        
        Args:
            x: X coordinate of the brick's top-left corner
            y: Y coordinate of the brick's top-left corner
            width: Width of the brick
            height: Height of the brick
            points: Points awarded when the brick is destroyed (default: 10)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.points = points
        self.destroyed = False
        
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick should no longer be rendered or collide with the ball.
        """
        self.destroyed = True
        
    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            True if the brick is destroyed, False otherwise
        """
        return self.destroyed
        
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the brick.
        
        Returns:
            A tuple containing (x, y) coordinates of the brick's top-left corner
        """
        return (self.x, self.y)
        
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the brick.
        
        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)
        
    def get_points(self) -> int:
        """
        Get the points awarded for destroying this brick.
        
        Returns:
            The number of points awarded for destroying this brick
        """
        return self.points