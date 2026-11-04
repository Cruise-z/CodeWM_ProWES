"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction behavior within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed when hit by the ball, contributing to the player's score.
    """

    def __init__(self, x: int, y: int, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize a new Brick instance.
        
        Args:
            x (int): Initial x-coordinate of the brick's top-left corner.
            y (int): Initial y-coordinate of the brick's top-left corner.
            width (int): Width of the brick (default: 75).
            height (int): Height of the brick (default: 20).
            color (Tuple[int, int, int]): RGB color tuple of the brick (default: red).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.destroyed = False
        
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick should no longer be rendered or participate
        in collision detection.
        """
        self.destroyed = True
        
    def get_rect(self) -> pygame.Rect:
        """
        Get the rectangular bounding box of the brick.
        
        Returns:
            pygame.Rect: Rectangle representing the brick's position and size.
        """
        return pygame.Rect(self.x, self.y, self.width, self.height)