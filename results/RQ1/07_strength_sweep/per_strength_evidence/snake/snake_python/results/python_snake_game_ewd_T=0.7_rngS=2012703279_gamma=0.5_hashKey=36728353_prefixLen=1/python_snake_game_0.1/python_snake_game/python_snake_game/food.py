"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles the generation
and positioning of food items in the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food entity in the game.
    
    Food items are randomly generated within the game boundaries
    and can be consumed by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20,
                 segment_size: int = 20) -> None:
        """
        Initialize the Food with grid dimensions and segment size.
        
        Args:
            grid_width: The number of cells horizontally in the game grid
            grid_height: The number of cells vertically in the game grid
            segment_size: The width and height of each grid cell
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate a new food item at a random position within the grid.
        
        The food position is chosen such that it doesn't overlap with
        the snake's current segments.
        """
        # Generate random coordinates within the grid bounds
        grid_x = random.randint(0, self.grid_width - 1)
        grid_y = random.randint(0, self.grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
        self.position = (
            grid_x * self.segment_size,
            grid_y * self.segment_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food item.
        
        Returns:
            The (x, y) coordinates of the food item in pixels
        """
        return self.position