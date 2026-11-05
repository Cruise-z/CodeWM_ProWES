"""
Ball module for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0,
                 speed_y: float = -5.0, color: Tuple[int, int, int] = (255, 255, 255)):
        """
        Initialize a new Ball instance.
        
        Args:
            x (float): Initial x-coordinate of the ball's center.
            y (float): Initial y-coordinate of the ball's center.
            radius (int): Radius of the ball in pixels.
            speed_x (float): Horizontal speed of the ball.
            speed_y (float): Vertical speed of the ball.
            color (Tuple[int, int, int]): RGB color tuple for the ball.
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.color = color
        
        # Create a rectangle for collision detection
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """
        Update the ball's position based on its speed.
        
        This method updates the ball's x and y coordinates and the associated
        rectangle for collision detection.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        
        # Update the rectangle position
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal (bool): If True, reverse horizontal direction.
            vertical (bool): If True, reverse vertical direction.
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the ball.
        
        Returns:
            Tuple[float, float]: A tuple containing (x, y) coordinates.
        """
        return (self.x, self.y)