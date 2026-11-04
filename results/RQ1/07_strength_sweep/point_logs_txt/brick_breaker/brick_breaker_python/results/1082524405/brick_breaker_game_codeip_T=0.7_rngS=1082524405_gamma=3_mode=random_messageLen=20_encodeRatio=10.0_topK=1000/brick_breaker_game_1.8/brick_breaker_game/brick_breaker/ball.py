"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces including
    the paddle, bricks, and walls.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """
        Initialize the Ball with starting position and movement properties.
        
        Args:
            x (float): Initial x-coordinate of the ball's center.
            y (float): Initial y-coordinate of the ball's center.
            radius (int): Radius of the ball (default: 10).
            speed_x (float): Horizontal speed of the ball (default: 5.0).
            speed_y (float): Vertical speed of the ball (default: -5.0).
        """
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        
        # Create a rectangle representing the ball's position and size
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        
    def move(self) -> None:
        """
        Update the ball's position based on its current speed.
        
        This method updates the ball's rectangle position by adding the 
        speed values to the current position.
        """
        self.rect.x += self.speed_x
        self.rect.y += self.speed_y
        
    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the collision surface.
        
        Args:
            direction (str): The direction of the bounce - 'horizontal', 'vertical', or 'both'.
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y
        elif direction == 'both':
            self.speed_x = -self.speed_x
            self.speed_y = -self.speed_y
            
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current center position of the ball.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the ball's center.
        """
        return (self.rect.centerx, self.rect.centery)
        
    def set_position(self, x: float, y: float) -> None:
        """
        Set the ball's position.
        
        Args:
            x (float): New x-coordinate for the ball's center.
            y (float): New y-coordinate for the ball's center.
        """
        self.rect.center = (x, y)
        
    def is_off_screen(self, screen_height: int) -> bool:
        """
        Check if the ball has gone off the bottom of the screen.
        
        Args:
            screen_height (int): Height of the game screen.
            
        Returns:
            bool: True if the ball is below the screen, False otherwise.
        """
        return self.rect.top > screen_height