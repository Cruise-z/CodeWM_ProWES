"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and rendering within the game world.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks can be destroyed by the ball and provide points when broken.
    Each brick has a position, size, and color.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
            color: RGB color tuple for the brick (default: red)
        """
        self.width = width
        self.height = height
        self.color = color
        
        # Initialize position
        self.x = float(x)
        self.y = float(y)
        
        # Create rectangle for collision detection
        self.rect = pygame.Rect(x, y, width, height)
        
        # Track if the brick is destroyed
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will not be rendered or participate in collisions.
        """
        self.destroyed = True