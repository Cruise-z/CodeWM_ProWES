"""
Brick entity for the brick breaker game.

This module defines the Brick class which represents individual bricks
in the game that can be destroyed by the ball.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks can be destroyed when hit by the ball, contributing to the player's score.
    """

    def __init__(self, x: float, y: float, width: int, height: int) -> None:
        """
        Initialize the brick with position and dimensions.
        
        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick
            height: Height of the brick
        """
        self.x: float = x
        self.y: float = y
        self.width: int = width
        self.height: int = height
        self.alive: bool = True
        self.color: Tuple[int, int, int] = (255, 0, 0)  # Default red color

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactable.
        """
        self.alive = False

    def get_rect(self) -> 'pygame.Rect':
        """
        Get the rectangular area occupied by the brick.
        
        Returns:
            A pygame.Rect object representing the brick's bounds
        """
        import pygame
        return pygame.Rect(self.x, self.y, self.width, self.height)