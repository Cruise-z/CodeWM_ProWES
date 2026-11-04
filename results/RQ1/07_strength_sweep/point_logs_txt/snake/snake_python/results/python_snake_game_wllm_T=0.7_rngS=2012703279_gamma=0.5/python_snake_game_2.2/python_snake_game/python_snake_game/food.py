"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game grid.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the game.
    
    The food appears at random positions within the game grid
    and is consumed by the snake when it collides with it.
    """

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid as (width, height)
            segment_size: The size of each grid cell in pixels
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._is_eaten = True  # Initially marked as eaten so it generates on first call

    def generate_food(self, snake_segments: list) -> None:
        """
        Generate food at a random position that doesn't overlap with the snake.
        
        Args:
            snake_segments: List of current snake segment positions
        """
        # Keep generating new positions until we find one not occupied by snake
        while True:
            # Generate random position within grid bounds
            grid_width, grid_height = self.grid_size
            x = random.randint(0, grid_width - 1)
            y = random.randint(0, grid_height - 1)
            
            # Convert to pixel coordinates
            self.position = (x * self.segment_size, y * self.segment_size)
            
            # Check if this position overlaps with any snake segment
            if self.position not in snake_segments:
                break
                
        self._is_eaten = False

    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten

    def mark_as_eaten(self) -> None:
        """
        Mark the food as eaten.
        """
        self._is_eaten = True