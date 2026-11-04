"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction logic.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed when hit by the ball, contributing to the player's score.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20,
                 color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """
        Initialize the brick with position, dimensions, and color.
        
        Args:
            x: x-coordinate of the brick's top-left corner
            y: y-coordinate of the brick's top-left corner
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
        
        Once destroyed, the brick will no longer be rendered or participate
        in collision detection.
        """
        self.destroyed = True