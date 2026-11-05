"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen, bounces off walls and paddles,
    and breaks bricks when it collides with them.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """
        Initialize a new Ball instance.
        
        Args:
            x (float): Initial x-coordinate of the ball.
            y (float): Initial y-coordinate of the ball.
            radius (int): Radius of the ball (default: 10).
            speed_x (float): Initial horizontal speed (default: 5.0).
            speed_y (float): Initial vertical speed (default: -5.0).
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.color = (255, 255, 255)  # White color

    def move(self) -> None:
        """
        Update the ball's position based on its current speed.
        """
        self.x += self.speed_x
        self.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the collision.
        
        Args:
            direction (str): Direction of bounce - 'horizontal' or 'vertical'
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y

    @property
    def rect(self) -> Tuple[int, int, int, int]:
        """
        Get the ball's rectangle representation for collision detection.
        
        Returns:
            Tuple[int, int, int, int]: (x, y, width, height) representing
            the ball's bounding box.
        """
        width = self.radius * 2
        height = self.radius * 2
        return (int(self.x - self.radius), int(self.y - self.radius), width, height)

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the ball's position to the specified coordinates.
        
        Args:
            x (float): New x-coordinate.
            y (float): New y-coordinate.
        """
        self.x = x
        self.y = y