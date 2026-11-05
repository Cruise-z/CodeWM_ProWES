"""
Brick entity for the brick breaker game.

This module defines the Brick class which represents the bricks in the game.
It handles the brick's state and destruction logic.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Each brick has a position, size, and a destroyed state. When hit by the ball,
    the brick can be marked as destroyed.
    """
    
    def __init__(self, x: float, y: float, width: float = 75.0, 
                 height: float = 20.0) -> None:
        """
        Initialize a new brick.
        
        Args:
            x: X coordinate of the brick's top-left corner
            y: Y coordinate of the brick's top-left corner
            width: Width of the brick (default: 75.0)
            height: Height of the brick (default: 20.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.destroyed = False
        
        # Create rectangle representation for collision detection
        self.rect = pygame.Rect(x, y, width, height)
    
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will not be rendered or participate in collisions.
        """
        self.destroyed = True
    
    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            True if the brick is destroyed, False otherwise
        """
        return self.destroyed