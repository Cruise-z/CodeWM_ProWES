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
        Initialize the brick with position, size, and color.
        
        Args:
            x (float): X-coordinate of the brick's center.
            y (float): Y-coordinate of the brick's center.
            width (int): Width of the brick (default: 75).
            height (int): Height of the brick (default: 20).
            color (Tuple[int, int, int]): RGB color tuple for the brick (default: red).
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.color = color
        self.destroyed = False
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular representation of the brick.
        
        Returns:
            pygame.Rect: Rectangle representing the brick's position and size.
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.x - self.width // 2,
                self.y - self.height // 2,
                self.width,
                self.height
            )
        return self._rect

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactable.
        """
        self.destroyed = True