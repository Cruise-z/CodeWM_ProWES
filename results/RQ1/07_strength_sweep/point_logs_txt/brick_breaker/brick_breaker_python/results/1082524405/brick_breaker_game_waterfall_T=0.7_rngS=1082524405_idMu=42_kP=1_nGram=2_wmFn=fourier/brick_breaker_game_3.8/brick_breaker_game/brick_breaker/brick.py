"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state
and destruction mechanics within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score
    when broken.
    """

    def __init__(self, x: float, y: float, width: float = 75.0, 
                 height: float = 20.0, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """
        Initialize a new brick.
        
        Args:
            x: X coordinate of the brick's top-left corner
            y: Y coordinate of the brick's top-left corner
            width: Width of the brick (default: 75.0)
            height: Height of the brick (default: 20.0)
            color: RGB color tuple for the brick (default: red)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        
        # Create a rectangle representing the brick for collision detection
        self.rect = pygame.Rect(x, y, width, height)
        
        # Track whether the brick is destroyed
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick should no longer be rendered or considered
        in collision detection.
        """
        self.destroyed = True

    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            True if the brick is destroyed, False otherwise
        """
        return self.destroyed

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the brick.
        
        Returns:
            A tuple containing (x, y) coordinates of the brick's top-left corner
        """
        return (self.x, self.y)

    def get_size(self) -> Tuple[float, float]:
        """
        Get the size of the brick.
        
        Returns:
            A tuple containing (width, height) of the brick
        """
        return (self.width, self.height)