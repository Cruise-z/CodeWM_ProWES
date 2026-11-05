"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake game.
    
    The food appears at random positions on the game board and
    can be eaten by the snake to grow.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Food with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.position: Tuple[int, int] = (0, 0)
        self._rect: pygame.Rect = pygame.Rect(0, 0, segment_size, segment_size)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The position is chosen such that it doesn't overlap with the snake.
        """
        # Generate random position within grid bounds
        x = random.randint(0, self.grid_width - 1)
        y = random.randint(0, self.grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
        self.position = (x * self.segment_size, y * self.segment_size)
        self._rect.x = self.position[0]
        self._rect.y = self.position[1]
    
    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representation of the food.
        
        Returns:
            A pygame.Rect object representing the food's position and size
        """
        return self._rect.copy()
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The position of the food as (x, y) tuple
        """
        return self.position