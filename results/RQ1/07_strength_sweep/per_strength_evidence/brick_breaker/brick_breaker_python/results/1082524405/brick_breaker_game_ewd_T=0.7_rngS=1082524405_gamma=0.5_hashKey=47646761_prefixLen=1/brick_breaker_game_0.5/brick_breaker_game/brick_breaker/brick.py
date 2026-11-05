"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks are destroyed when hit by the ball. Each brick has a position,
    size, and an active state indicating whether it's still present on screen.
    """

    def __init__(self, x: float, y: float, width: int, height: int) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick's top-left corner
            y: Initial y-coordinate of the brick's top-left corner
            width: Width of the brick rectangle
            height: Height of the brick rectangle
        """
        self._rect = pygame.Rect(x, y, width, height)
        self._width = width
        self._height = height
        self._is_active = True  # Brick is initially active (not destroyed)

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the brick's rectangle representation.
        
        Returns:
            A pygame.Rect object representing the brick's position and size
        """
        return self._rect

    @property
    def is_active(self) -> bool:
        """
        Get the active state of the brick.
        
        Returns:
            True if the brick is still active, False if destroyed
        """
        return self._is_active

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be considered active
        and will typically be removed from rendering and collision detection.
        """
        self._is_active = False