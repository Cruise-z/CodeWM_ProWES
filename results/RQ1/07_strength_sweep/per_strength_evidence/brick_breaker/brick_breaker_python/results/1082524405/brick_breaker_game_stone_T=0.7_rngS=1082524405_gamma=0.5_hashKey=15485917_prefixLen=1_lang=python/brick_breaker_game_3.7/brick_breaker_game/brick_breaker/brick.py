"""
Brick entity for the brick breaker game.

This module defines the Brick class which represents individual bricks
in the game that can be destroyed by the ball.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks are destroyed when hit by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize the brick with position and dimensions.
        
        Args:
            x: Initial x coordinate of the brick
            y: Initial y coordinate of the brick
            width: Width of the brick
            height: Height of the brick
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.alive = True
        self.color = (255, 0, 0)  # Default red color

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactive.
        """
        self.alive = False

    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representation of the brick.
        
        Returns:
            A pygame.Rect object representing the brick's bounds
        """
        return pygame.Rect(self.x, self.y, self.width, self.height)