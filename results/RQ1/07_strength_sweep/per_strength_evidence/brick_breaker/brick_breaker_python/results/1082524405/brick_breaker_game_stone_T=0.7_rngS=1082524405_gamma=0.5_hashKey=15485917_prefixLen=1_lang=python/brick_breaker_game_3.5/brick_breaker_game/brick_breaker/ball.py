"""
Ball entity for the brick breaker game.

This module defines the Ball class which represents the ball in the game.
It handles the ball's position, movement, and bouncing behavior.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the brick breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: float, y: float, dx: float, dy: float) -> None:
        """
        Initialize the ball with position and velocity.
        
        Args:
            x: Initial x coordinate of the ball
            y: Initial y coordinate of the ball
            dx: Horizontal velocity of the ball
            dy: Vertical velocity of the ball
        """
        self.x = x
        self.y = y
        self.dx = dx
        self.dy = dy
        self.radius = 10

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates by adding
        the respective velocity values (dx and dy).
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse the horizontal velocity (dx)
            vertical: If True, reverse the vertical velocity (dy)
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy