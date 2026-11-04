"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and rendering within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks can be destroyed by the ball and provide points when broken.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize the brick with position, size, and color.
        
        Args:
            x (float): X-coordinate of the brick's center
            y (float): Y-coordinate of the brick's center
            width (int): Width of the brick (default: 75)
            height (int): Height of the brick (default: 20)
            color (Tuple[int, int, int]): RGB color tuple for the brick (default: red)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.color = color
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be rendered or participate
        in collision detection.
        """
        self.destroyed = True