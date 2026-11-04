"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which represents the bricks that the player
must break using the ball.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score
    when broken.
    """

    def __init__(self, x: float, y: float, width: float = 60.0, height: float = 20.0) -> None:
        """
        Initialize the brick with position and dimensions.
        
        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick
            height: Height of the brick
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.alive = True
        self.color = (255, 0, 0)  # Default red color

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactable.
        """
        self.alive = False

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the brick.
        
        Returns:
            A tuple representing (left, top, right, bottom) coordinates
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )