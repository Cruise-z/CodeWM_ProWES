"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which represents the bricks that the player
needs to break with the ball.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed when hit by the ball. Each brick has a position,
    dimensions, and a state indicating whether it still exists.
    """

    def __init__(self, x: float, y: float, width: float = 50.0, height: float = 20.0) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 50.0)
            height: Height of the brick (default: 20.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.exists = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once a brick is destroyed, it will no longer be visible or interactable
        in the game.
        """
        self.exists = False