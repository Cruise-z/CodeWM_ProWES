"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction mechanics.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed when hit by the ball, contributing to the
    player's score.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
            color: RGB color tuple of the brick (default: red)
        """
        self.width = width
        self.height = height
        self.color = color
        self.rect = pygame.Rect(x, y, width, height)
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactable.
        """
        self.destroyed = True