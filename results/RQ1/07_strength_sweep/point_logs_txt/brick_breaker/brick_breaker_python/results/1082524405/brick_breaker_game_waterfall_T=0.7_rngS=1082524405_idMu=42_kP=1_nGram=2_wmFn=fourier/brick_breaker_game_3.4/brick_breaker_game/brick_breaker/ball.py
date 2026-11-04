"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents a ball in the brick breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, 
                 speed_y: float = -5.0, color: Tuple[int, int, int] = (255, 255, 255)):
        """
        Initialize a new ball.
        
        Args:
            x: Initial x coordinate of the ball's center
            y: Initial y coordinate of the ball's center
            radius: Radius of the ball
            speed_x: Initial horizontal speed (pixels per frame)
            speed_y: Initial vertical speed (pixels per frame)
            color: RGB color tuple for the ball
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.color = color
        
        # Create a rectangle representation for collision detection
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """
        Update the ball's position based on its speed.
        
        This method should be called every frame to animate the ball.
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
            horizontal: If True, reverse the horizontal speed
            vertical: If True, reverse the vertical speed
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y

    def draw(self, screen: pygame.Surface) -> None:
        """
        Draw the ball on the given screen.
        
        Args:
            screen: Pygame surface to draw the ball on
        """
        pygame.draw.circle(screen, self.color, (int(self.x), int(self.y)), self.radius)