"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score
    when broken.
    """

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick
            height: Height of the brick
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.active: bool = True
        self.color: Tuple[int, int, int] = (255, 0, 0)  # Default red color

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactive
        in the game.
        """
        self.active = False