"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state
and destruction within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, 
                 color: Tuple[int, int, int] = (255, 255, 255), points: int = 10):
        """
        Initialize a new brick.
        
        Args:
            x: X coordinate of the brick's top-left corner
            y: Y coordinate of the brick's top-left corner
            width: Width of the brick
            height: Height of the brick
            color: RGB color tuple for the brick
            points: Points awarded when the brick is destroyed
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.points = points
        self.destroyed = False
        
        # Create a rectangle representation for collision detection
        self.rect = pygame.Rect(x, y, width, height)

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will not be drawn or participate in collisions.
        """
        self.destroyed = True

    def draw(self, screen: pygame.Surface) -> None:
        """
        Draw the brick on the given screen if it hasn't been destroyed.
        
        Args:
            screen: Pygame surface to draw the brick on
        """
        if not self.destroyed:
            pygame.draw.rect(screen, self.color, self.rect)