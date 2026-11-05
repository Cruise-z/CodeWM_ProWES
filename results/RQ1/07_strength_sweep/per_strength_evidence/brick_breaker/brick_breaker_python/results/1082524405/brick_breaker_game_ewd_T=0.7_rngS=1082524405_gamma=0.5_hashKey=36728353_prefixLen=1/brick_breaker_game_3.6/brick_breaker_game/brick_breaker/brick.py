"""Brick entity for the brick breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""
    
    def __init__(self, x: float, y: float, width: int = 75, height: int = 20):
        """Initialize the brick with position and dimensions.
        
        Args:
            x: Initial x coordinate of the brick top-left corner
            y: Initial y coordinate of the brick top-left corner
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = (255, 0, 0)
        self.destroyed = False
    
    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.destroyed = True
    
    def get_rect(self) -> pygame.Rect:
        """Get the rectangular area occupied by the brick.
        
        Returns:
            pygame.Rect: Rectangle representing the brick's boundaries
        """
        return pygame.Rect(
            int(self.x),
            int(self.y),
            self.width,
            self.height
        )
    
    def reset_position(self, x: float, y: float) -> None:
        """Reset the brick to a new position.
        
        Args:
            x: New x coordinate of the brick top-left corner
            y: New y coordinate of the brick top-left corner
        """
        self.x = x
        self.y = y
        self.destroyed = False