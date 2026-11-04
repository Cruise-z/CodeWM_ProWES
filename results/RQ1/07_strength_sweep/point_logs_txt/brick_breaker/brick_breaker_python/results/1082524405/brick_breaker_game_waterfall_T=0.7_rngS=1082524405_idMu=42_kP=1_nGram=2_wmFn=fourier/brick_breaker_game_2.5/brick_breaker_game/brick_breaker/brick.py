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
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize a new brick.
        
        Args:
            x: X coordinate of the brick's top-left corner
            y: Y coordinate of the brick's top-left corner
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
            color: RGB color tuple for the brick (default: red)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.color = color
        self.destroyed = False
        
        # Create a rectangle representing the brick for collision detection
        self.rect = pygame.Rect(x, y, width, height)

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will not be drawn or participate in collisions.
        """
        self.destroyed = True