"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking within the game.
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
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
        """
        self.width = width
        self.height = height
        self.reset_position(x, y)
        self.destroyed = False

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the brick's position to the specified coordinates.
        
        Args:
            x: New x-coordinate for the brick's top-left corner
            y: New y-coordinate for the brick's top-left corner
        """
        self.x = x
        self.y = y
        self.rect = pygame.Rect(x, y, self.width, self.height)

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactable
        in the game.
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
        Get the current position of the brick.
        
        Returns:
            A tuple containing (x, y) coordinates of the brick's top-left corner
        """
        return (self.x, self.y)