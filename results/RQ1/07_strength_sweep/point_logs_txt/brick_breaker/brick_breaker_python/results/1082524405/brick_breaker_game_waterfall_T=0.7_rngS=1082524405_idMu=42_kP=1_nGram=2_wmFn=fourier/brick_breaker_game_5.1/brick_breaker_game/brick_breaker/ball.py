"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the brick breaker game.
    
    The ball moves around the screen, bounces off walls and the paddle,
    and interacts with bricks.
    """

    def __init__(self, position: Tuple[int, int], velocity: Tuple[int, int], 
                 radius: int = 10, color: Tuple[int, int, int] = (255, 255, 255)):
        """
        Initialize a new ball.
        
        Args:
            position: Initial position of the ball (x, y)
            velocity: Initial velocity of the ball (dx, dy)
            radius: Radius of the ball
            color: RGB color tuple for the ball
        """
        self.position = list(position)
        self.velocity = list(velocity)
        self.radius = radius
        self.color = color
        
        # Create a rectangle representation for collision detection
        self.rect = pygame.Rect(
            self.position[0] - self.radius,
            self.position[1] - self.radius,
            self.radius * 2,
            self.radius * 2
        )

    def move(self) -> None:
        """
        Move the ball according to its velocity.
        
        Updates the ball's position and rectangle based on current velocity.
        """
        self.position[0] += self.velocity[0]
        self.position[1] += self.velocity[1]
        
        # Update the rectangle position
        self.rect.x = self.position[0] - self.radius
        self.rect.y = self.position[1] - self.radius

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse the horizontal velocity
            vertical: If True, reverse the vertical velocity
        """
        if horizontal:
            self.velocity[0] = -self.velocity[0]
        if vertical:
            self.velocity[1] = -self.velocity[1]