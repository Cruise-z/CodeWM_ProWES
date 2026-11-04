"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction behavior within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float = 75.0, height: float = 20.0, points: int = 10):
        """
        Initialize a new Brick instance.

        Args:
            x (float): Initial x-coordinate of the brick's top-left corner.
            y (float): Initial y-coordinate of the brick's top-left corner.
            width (float): Width of the brick (default: 75.0).
            height (float): Height of the brick (default: 20.0).
            points (int): Points awarded when the brick is destroyed (default: 10).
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
        
        Once destroyed, the brick should no longer be rendered or interacted with.
        """
        self.destroyed = True
    
    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding rectangle of the brick.
        
        Returns:
            Tuple[float, float, float, float]: A tuple representing 
            (left, top, width, height) of the brick's bounding box.
        """
        return (self.x, self.y, self.width, self.height)