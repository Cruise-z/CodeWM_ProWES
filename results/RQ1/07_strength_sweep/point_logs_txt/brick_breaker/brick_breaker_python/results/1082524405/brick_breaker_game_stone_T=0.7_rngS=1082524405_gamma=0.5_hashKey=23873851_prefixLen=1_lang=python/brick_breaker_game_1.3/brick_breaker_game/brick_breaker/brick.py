"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which represents the bricks
in the game that can be destroyed by the ball.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed when hit by the ball, contributing to the player's score.
    """

    def __init__(self, x: float, y: float, width: float, height: float, points: int = 10) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick
            height: Height of the brick
            points: Points awarded for destroying this brick (default: 10)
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

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the brick.
        
        Returns:
            A tuple containing (x, y, width, height) representing the brick's bounds
        """
        return (self.x, self.y, self.width, self.height)