"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces according to
    physics rules. It has a position, velocity, and size.
    """

    def __init__(self, x: float, y: float, width: int, height: int) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            width: Width of the ball rectangle
            height: Height of the ball rectangle
        """
        self._rect = pygame.Rect(x, y, width, height)
        self._dx = 5.0  # Horizontal velocity
        self._dy = -5.0  # Vertical velocity
        
    @property
    def rect(self) -> pygame.Rect:
        """
        Get the ball's rectangle representation.
        
        Returns:
            A pygame.Rect object representing the ball's position and size
        """
        return self._rect
        
    @property
    def dx(self) -> float:
        """
        Get the horizontal velocity of the ball.
        
        Returns:
            The horizontal velocity component
        """
        return self._dx
        
    @property
    def dy(self) -> float:
        """
        Get the vertical velocity of the ball.
        
        Returns:
            The vertical velocity component
        """
        return self._dy
        
    def move(self) -> None:
        """
        Move the ball by its velocity vector.
        
        Updates the ball's position based on its current velocity.
        """
        self._rect.x += self._dx
        self._rect.y += self._dy
        
    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction upon collision.
        
        Args:
            direction: Either "horizontal" or "vertical" to specify bounce axis
            
        Raises:
            ValueError: If direction is not "horizontal" or "vertical"
        """
        if direction == "horizontal":
            self._dx = -self._dx
        elif direction == "vertical":
            self._dy = -self._dy
        else:
            raise ValueError("Direction must be either 'horizontal' or 'vertical'")