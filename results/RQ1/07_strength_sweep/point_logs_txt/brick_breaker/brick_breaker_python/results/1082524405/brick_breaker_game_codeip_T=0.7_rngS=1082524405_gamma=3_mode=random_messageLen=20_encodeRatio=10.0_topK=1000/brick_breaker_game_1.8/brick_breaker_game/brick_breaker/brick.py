"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and visual representation.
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
        Initialize the Brick with position, size, and color.
        
        Args:
            x (float): X-coordinate of the brick's top-left corner.
            y (float): Y-coordinate of the brick's top-left corner.
            width (int): Width of the brick (default: 75).
            height (int): Height of the brick (default: 20).
            color (Tuple[int, int, int]): RGB color tuple for the brick (default: red).
        """
        self.width = width
        self.height = height
        self.color = color
        
        # Create a rectangle representing the brick's position and size
        self.rect = pygame.Rect(x, y, width, height)
        
        # Track whether the brick is destroyed
        self.destroyed = False
        
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactable.
        """
        self.destroyed = True
        
    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            bool: True if the brick is destroyed, False otherwise.
        """
        return self.destroyed
        
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current top-left position of the brick.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the brick's top-left corner.
        """
        return (self.rect.x, self.rect.y)
        
    def set_position(self, x: float, y: float) -> None:
        """
        Set the brick's position.
        
        Args:
            x (float): New x-coordinate for the brick's top-left corner.
            y (float): New y-coordinate for the brick's top-left corner.
        """
        self.rect.topleft = (x, y)
        
    def get_size(self) -> Tuple[int, int]:
        """
        Get the dimensions of the brick.
        
        Returns:
            Tuple[int, int]: The (width, height) of the brick.
        """
        return (self.width, self.height)
        
    def set_size(self, width: int, height: int) -> None:
        """
        Set the dimensions of the brick.
        
        Args:
            width (int): New width of the brick.
            height (int): New height of the brick.
        """
        self.width = width
        self.height = height
        self.rect.size = (width, height)
        
    def get_color(self) -> Tuple[int, int, int]:
        """
        Get the color of the brick.
        
        Returns:
            Tuple[int, int, int]: RGB color tuple of the brick.
        """
        return self.color
        
    def set_color(self, color: Tuple[int, int, int]) -> None:
        """
        Set the color of the brick.
        
        Args:
            color (Tuple[int, int, int]): New RGB color tuple for the brick.
        """
        self.color = color