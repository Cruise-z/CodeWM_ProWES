"""
Brick module for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking.
"""

import pygame
from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score
    when broken.
    """

    def __init__(self, x: float, y: float, width: int, height: int, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick
            height: Height of the brick
            color: RGB color tuple for the brick (default: red)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.destroyed = False
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the bounding rectangle of the brick.
        
        Returns:
            pygame.Rect representing the brick's bounding box
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.x,
                self.y,
                self.width,
                self.height
            )
        return self._rect

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick should no longer be rendered or collide
        with the ball.
        """
        self.destroyed = True

    def reset(self) -> None:
        """
        Reset the brick to its initial unbroken state.
        
        This allows the brick to be reused in subsequent levels or games.
        """
        self.destroyed = False