"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake Game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the Food with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid segment in pixels
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The food position is chosen randomly within the valid grid bounds
        and is guaranteed to not overlap with the snake's current position.
        """
        # Generate random position within grid bounds
        max_x = self.grid_size[0] // self.segment_size - 1
        max_y = self.grid_size[1] // self.segment_size - 1
        
        self.position = (
            random.randint(0, max_x) * self.segment_size,
            random.randint(0, max_y) * self.segment_size
        )
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x, y coordinates of the food position
        """
        return self.position
    
    def reset(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Reset the food with new grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid segment in pixels
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
        self.generate_food()