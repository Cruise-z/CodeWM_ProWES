"""
Brick entity for the brick breaker game.

This module defines the Brick class which represents individual bricks
that the player must break to win the game.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Each brick has a position, size, and a state indicating whether it's
    still alive or has been destroyed.
    """
    
    def __init__(self, x: int, y: int, width: int = 75, height: int = 20) -> None:
        """
        Initialize the brick with position and size.
        
        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x, y, width, height)
        self.alive = True
        
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactable.
        """
        self.alive = False
        
    def is_alive(self) -> bool:
        """
        Check if the brick is still alive.
        
        Returns:
            True if the brick is alive, False otherwise
        """
        return self.alive