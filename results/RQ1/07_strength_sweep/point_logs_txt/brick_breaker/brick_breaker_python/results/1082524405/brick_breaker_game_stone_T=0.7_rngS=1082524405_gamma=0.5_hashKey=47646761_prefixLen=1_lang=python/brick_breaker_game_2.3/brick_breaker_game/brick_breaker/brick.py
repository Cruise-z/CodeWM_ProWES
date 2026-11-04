"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction behavior within the game.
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
        Initialize a new Brick instance.
        
        Args:
            x (float): Initial x-coordinate of the brick.
            y (float): Initial y-coordinate of the brick.
            width (int): Width of the brick (default: 75).
            height (int): Height of the brick (default: 20).
            color (Tuple[int, int, int]): RGB color of the brick (default: red).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactable.
        """
        self.destroyed = True

    @property
    def rect(self) -> Tuple[int, int, int, int]:
        """
        Get the brick's rectangle representation for collision detection.
        
        Returns:
            Tuple[int, int, int, int]: (x, y, width, height) representing
            the brick's bounding box.
        """
        return (int(self.x), int(self.y), self.width, self.height)