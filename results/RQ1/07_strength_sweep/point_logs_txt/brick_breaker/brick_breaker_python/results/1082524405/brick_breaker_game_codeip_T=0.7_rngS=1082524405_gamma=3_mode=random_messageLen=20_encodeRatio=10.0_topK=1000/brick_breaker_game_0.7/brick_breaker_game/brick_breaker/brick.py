"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and rendering.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20,
                 color: Tuple[int, int, int] = (255, 255, 255), points: int = 10):
        """
        Initialize the brick with position, size, color, and point value.
        
        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
            color: RGB color tuple (default: white)
            points: Points awarded when brick is destroyed (default: 10)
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

    def destroy(self) -> bool:
        """
        Mark the brick as destroyed.
        
        Returns:
            bool: True if the brick was successfully destroyed, False if already destroyed
        """
        if not self.destroyed:
            self.destroyed = True
            return True
        return False