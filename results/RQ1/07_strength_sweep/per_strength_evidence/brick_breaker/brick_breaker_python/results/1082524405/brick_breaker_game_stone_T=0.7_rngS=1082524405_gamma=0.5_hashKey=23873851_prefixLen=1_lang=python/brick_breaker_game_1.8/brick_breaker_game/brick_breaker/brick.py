"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which represents individual bricks
in the game that can be destroyed by the ball.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks are positioned on the screen and can be destroyed when hit by the ball.
    Each brick has position, dimensions, and a state indicating whether it's alive.
    """

    def __init__(self, x: float, y: float, width: int = 60, height: int = 20) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick's top-left corner
            y: Initial y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 60)
            height: Height of the brick (default: 20)
        """
        self.x: float = x
        self.y: float = y
        self.width: int = width
        self.height: int = height
        self.alive: bool = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be considered part of the game.
        """
        self.alive = False

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the brick.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        return (self.x, self.y, self.x + self.width, self.y + self.height)