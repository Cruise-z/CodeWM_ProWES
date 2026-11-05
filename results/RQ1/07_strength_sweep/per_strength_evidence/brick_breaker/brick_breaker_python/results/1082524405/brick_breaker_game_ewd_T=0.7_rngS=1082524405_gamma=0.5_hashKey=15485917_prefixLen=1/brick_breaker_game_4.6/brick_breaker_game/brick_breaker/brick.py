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
        
        # Create rectangle representation for collision detection
        self.rect = pygame.Rect(x, y, width, height)
        
        # Track whether the brick is destroyed
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer participate in collisions
        or be rendered on screen.
        """
        self.destroyed = True

    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            True if the brick is destroyed, False otherwise
        """
        return self.destroyed

    def set_position(self, x: float, y: float) -> None:
        """
        Set the brick's position directly.
        
        Args:
            x: New x-coordinate of the brick's top-left corner
            y: New y-coordinate of the brick's top-left corner
        """
        self.x = float(x)
        self.y = float(y)
        
        # Update the rectangle representation
        self.rect.x = int(self.x)
        self.rect.y = int(self.y)
        
    def get_bounds(self) -> Tuple[int, int, int, int]:
        """
        Get the brick's bounding box coordinates.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        return (
            self.rect.left,
            self.rect.top,
            self.rect.right,
            self.rect.bottom
        )