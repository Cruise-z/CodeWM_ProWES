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

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new brick.
        
        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick
            height: Height of the brick
        """
        self.rect = pygame.Rect(x, y, width, height)
        self.is_active = True
        self.color = (255, 0, 0)  # Default red color

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be rendered or participate
        in collision detection.
        """
        self.is_active = False

    def get_position(self) -> Tuple[float, float]:
        """
        Get the brick's position.
        
        Returns:
            A tuple containing (x, y) coordinates of the brick
        """
        return (self.rect.x, self.rect.y)

    def get_size(self) -> Tuple[float, float]:
        """
        Get the brick's dimensions.
        
        Returns:
            A tuple containing (width, height) of the brick
        """
        return (self.rect.width, self.rect.height)