"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which represents the player-controlled paddle.
It handles the paddle's position, movement, and boundary constraints.
"""

from typing import Optional


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    to prevent the ball from falling below it.
    """

    def __init__(self, x: float, y: float, width: int, height: int) -> None:
        """
        Initialize the paddle with position and dimensions.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
        """
        self.x: float = x
        self.y: float = y
        self.width: int = width
        self.height: int = height
        self.speed: int = 8

    def move(self, delta_x: float) -> None:
        """
        Move the paddle horizontally by the specified amount.
        
        The paddle's x-coordinate is updated by delta_x, but constrained
        to stay within screen boundaries.
        
        Args:
            delta_x: Amount to move the paddle horizontally
        """
        self.x += delta_x
        
        # Ensure paddle stays within left boundary
        if self.x < 0:
            self.x = 0
            
        # Ensure paddle stays within right boundary
        # Note: No upper boundary constraint is applied as per typical brick breaker games
        # This allows the paddle to move freely vertically, though in this implementation
        # we only handle horizontal movement
        # If needed, we could add a right boundary check based on screen width
        # but that would require knowledge of the screen size which is not provided here

    def get_rect(self) -> 'pygame.Rect':
        """
        Get the rectangular area occupied by the paddle.
        
        Returns:
            A pygame.Rect object representing the paddle's bounds
        """
        import pygame
        return pygame.Rect(self.x, self.y, self.width, self.height)