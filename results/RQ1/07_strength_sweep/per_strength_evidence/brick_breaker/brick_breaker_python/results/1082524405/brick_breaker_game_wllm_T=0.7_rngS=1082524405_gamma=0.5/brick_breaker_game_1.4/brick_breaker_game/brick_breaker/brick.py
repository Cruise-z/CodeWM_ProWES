"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which represents the bricks that the player
must break to win the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score
    when broken.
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
        
        Once a brick is destroyed, it will no longer be visible or interactable
        in the game.
        """
        self.exists = False