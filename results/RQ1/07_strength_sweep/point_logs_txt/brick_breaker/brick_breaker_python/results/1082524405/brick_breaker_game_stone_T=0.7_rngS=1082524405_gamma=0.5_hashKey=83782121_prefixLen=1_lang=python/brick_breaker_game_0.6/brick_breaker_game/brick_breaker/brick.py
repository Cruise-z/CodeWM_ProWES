"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction mechanics within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize a new Brick instance.
        
        Args:
            x (float): Initial x-coordinate of the brick's top-left corner.
            y (float): Initial y-coordinate of the brick's top-left corner.
            width (int): Width of the brick in pixels. Defaults to 75.
            height (int): Height of the brick in pixels. Defaults to 20.
            color (Tuple[int, int, int]): RGB color tuple for the brick. Defaults to red (255, 0, 0).
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.color = color
        self.rect = pygame.Rect(x, y, width, height)
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        This method sets the brick's destroyed flag to True and updates
        its rectangle to an invalid position to prevent further collisions.
        """
        self.destroyed = True
        # Move the brick off-screen to prevent further collisions
        self.rect.x = -100
        self.rect.y = -100