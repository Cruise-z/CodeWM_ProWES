"""
Brick module for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction mechanics.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20,
                 color: Tuple[int, int, int] = (255, 0, 0), points: int = 10):
        """
        Initialize a new Brick instance.
        
        Args:
            x (float): X-coordinate of the brick's top-left corner.
            y (float): Y-coordinate of the brick's top-left corner.
            width (int): Width of the brick in pixels.
            height (int): Height of the brick in pixels.
            color (Tuple[int, int, int]): RGB color tuple for the brick.
            points (int): Points awarded when this brick is destroyed.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.points = points
        self.destroyed = False
        
        # Create a rectangle for collision detection
        self.rect = pygame.Rect(x, y, width, height)

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactable.
        """
        self.destroyed = True

    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            bool: True if the brick is destroyed, False otherwise.
        """
        return self.destroyed