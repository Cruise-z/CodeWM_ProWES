"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which represents the bricks in the game.
Each brick has a position, size, and a state indicating whether it's destroyed.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed when hit by the ball. Once destroyed,
    they are no longer visible or collidable.
    """

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick
            height: Height of the brick
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.exists: bool = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        After calling this method, the brick will no longer be visible
        or collidable in the game.
        """
        self.exists = False