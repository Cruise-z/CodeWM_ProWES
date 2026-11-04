"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and rendering.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """
    
    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize the brick with position, size, and color.
        
        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
            color: RGB color tuple for the brick (default: (255, 0, 0) - red)
        """
        self.width = width
        self.height = height
        self.color = color
        self.rect = pygame.Rect(x, y, width, height)
        self.destroyed = False
        
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        This method sets the destroyed flag to True, indicating the brick
        should no longer be rendered or considered in collisions.
        """
        self.destroyed = True
        
    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            True if the brick is destroyed, False otherwise
        """
        return self.destroyed
        
    def get_center(self) -> Tuple[float, float]:
        """
        Get the center coordinates of the brick.
        
        Returns:
            Tuple of (x, y) center coordinates
        """
        return (self.rect.centerx, self.rect.centery)