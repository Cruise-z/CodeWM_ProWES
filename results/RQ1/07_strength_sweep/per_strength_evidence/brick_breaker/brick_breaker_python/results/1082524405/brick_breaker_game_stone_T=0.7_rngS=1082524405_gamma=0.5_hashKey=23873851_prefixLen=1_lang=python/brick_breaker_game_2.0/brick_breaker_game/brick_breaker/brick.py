"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which represents individual bricks
in the game that can be destroyed by the ball.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks are destroyed when hit by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float = 75.0, height: float = 20.0) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick's top-left corner
            y: Initial y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75.0)
            height: Height of the brick (default: 20.0)
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.alive: bool = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick cannot be hit again.
        """
        self.alive = False

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the brick.
        
        Returns:
            Tuple of (x, y, width, height) representing the brick's bounds
        """
        return (self.x, self.y, self.width, self.height)