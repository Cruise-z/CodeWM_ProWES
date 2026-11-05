"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state
and destruction mechanics within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score
    when broken.
    """

    def __init__(self, position: Tuple[int, int], width: int = 75, 
                 height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize a new brick.
        
        Args:
            position: Initial position of the brick (x, y)
            width: Width of the brick
            height: Height of the brick
            color: RGB color tuple for the brick
        """
        self.position = list(position)
        self.width = width
        self.height = height
        self.color = color
        self.destroyed = False
        
        # Create a rectangle representation for collision detection
        self.rect = pygame.Rect(
            self.position[0],
            self.position[1],
            self.width,
            self.height
        )

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer participate in collisions
        or be displayed on screen.
        """
        self.destroyed = True