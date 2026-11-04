"""
Brick entity for the brick breaker game.

This module defines the Brick class which represents the bricks in the game.
Each brick has a state and can be destroyed when hit by the ball.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks are destroyed when hit by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new brick.
        
        Args:
            x: Initial x coordinate of the brick
            y: Initial y coordinate of the brick
            width: Width of the brick
            height: Height of the brick
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.alive: bool = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick is removed from the game.
        """
        self.alive = False

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the brick.
        
        Returns:
            A tuple containing (x, y, width, height) representing the brick's bounds
        """
        return (self.x, self.y, self.width, self.height)