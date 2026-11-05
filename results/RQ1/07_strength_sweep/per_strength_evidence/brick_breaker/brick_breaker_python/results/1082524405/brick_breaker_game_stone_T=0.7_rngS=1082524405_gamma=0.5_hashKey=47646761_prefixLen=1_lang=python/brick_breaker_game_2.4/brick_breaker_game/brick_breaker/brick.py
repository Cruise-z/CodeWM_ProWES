"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction behavior within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed when hit by the ball, contributing to the player's score.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, points: int = 10):
        """
        Initialize a new Brick instance.
        
        Args:
            x (float): Initial x-coordinate of the brick.
            y (float): Initial y-coordinate of the brick.
            width (int): Width of the brick (default: 75).
            height (int): Height of the brick (default: 20).
            points (int): Points awarded when brick is destroyed (default: 10).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.points = points
        self.color = (255, 0, 0)  # Red color
        self.destroyed = False

    def destroy(self) -> bool:
        """
        Mark the brick as destroyed.
        
        Returns:
            bool: True if the brick was successfully destroyed, False if already destroyed.
        """
        if not self.destroyed:
            self.destroyed = True
            return True
        return False

    @property
    def rect(self) -> Tuple[int, int, int, int]:
        """
        Get the brick's rectangle representation for collision detection.
        
        Returns:
            Tuple[int, int, int, int]: (x, y, width, height) representing
            the brick's bounding box.
        """
        return (int(self.x), int(self.y), self.width, self.height)