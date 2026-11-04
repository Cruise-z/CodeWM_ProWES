"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen, bounces off walls and objects,
    and is controlled by the game's physics system.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            radius: Radius of the ball (default: 10)
            speed_x: Initial horizontal speed (default: 5.0)
            speed_y: Initial vertical speed (default: -5.0)
        """
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.reset_position(x, y)

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the ball's position to the specified coordinates.
        
        Args:
            x: New x-coordinate for the ball's center
            y: New y-coordinate for the ball's center
        """
        self.x = x
        self.y = y
        self.rect = pygame.Rect(x - self.radius, y - self.radius, self.radius * 2, self.radius * 2)

    def move(self) -> None:
        """
        Update the ball's position based on its current speed.
        
        This method updates the ball's coordinates and rectangle representation
        based on the current speed values.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse the horizontal speed
            vertical: If True, reverse the vertical speed
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the ball.
        
        Returns:
            A tuple containing (x, y) coordinates of the ball's center
        """
        return (self.x, self.y)