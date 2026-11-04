"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and rendering within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score
    when broken.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick's center
            y: Initial y-coordinate of the brick's center
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
        """
        self.width = width
        self.height = height
        self.destroyed = False
        
        # Create a rectangle representing the brick's position and size
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be rendered or collide
        with the ball.
        """
        self.destroyed = True

    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            True if the brick is destroyed, False otherwise
        """
        return self.destroyed

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current center position of the brick.
        
        Returns:
            A tuple containing (x, y) coordinates of the brick's center
        """
        return (self.rect.centerx, self.rect.centery)