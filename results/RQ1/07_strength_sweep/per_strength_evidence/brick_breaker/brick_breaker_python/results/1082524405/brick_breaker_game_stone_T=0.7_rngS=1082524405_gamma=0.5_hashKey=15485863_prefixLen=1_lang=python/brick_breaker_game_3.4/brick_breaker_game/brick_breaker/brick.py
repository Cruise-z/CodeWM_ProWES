"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state
and destruction logic.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks can be destroyed by the ball and disappear from the game.
    """
    
    def __init__(self, x: float, y: float, width: int = 75, height: int = 20,
                 color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """
        Initialize the brick with position, dimensions, and color.
        
        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
            color: RGB color tuple for the brick (default: red)
        """
        self.width = width
        self.height = height
        self.color = color
        self.rect = pygame.Rect(x, y, width, height)
        self.destroyed = False
        
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will be removed from the game.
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
        Get the current top-left position of the brick.
        
        Returns:
            Tuple containing (x, y) coordinates
        """
        return (self.rect.x, self.rect.y)