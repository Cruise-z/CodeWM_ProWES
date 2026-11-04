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

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize the Brick with position, size, and appearance properties.
        
        Args:
            x (float): Initial x-coordinate of the brick's top-left corner.
            y (float): Initial y-coordinate of the brick's top-left corner.
            width (int): Width of the brick (default: 75).
            height (int): Height of the brick (default: 20).
            color (Tuple[int, int, int]): RGB color tuple for the brick (default: red).
        """
        self.width = width
        self.height = height
        self.color = color
        
        # Create a rectangle representing the brick's position and size
        self.rect = pygame.Rect(x, y, width, height)
        
        # Track whether the brick is active (not destroyed)
        self.active = True
        
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be rendered or participate
        in collision detection.
        """
        self.active = False
        
    def is_active(self) -> bool:
        """
        Check if the brick is still active (not destroyed).
        
        Returns:
            bool: True if the brick is active, False otherwise.
        """
        return self.active
        
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current top-left position of the brick.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the brick's top-left corner.
        """
        return (self.rect.x, self.rect.y)