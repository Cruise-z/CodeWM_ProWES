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
    
    Food items are generated at random positions and consumed by the snake
    to grow longer. The food has a fixed size and position within the game grid.
    """
    
    def __init__(self, grid_size: Tuple[int, int], 
                 segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid segment in pixels
        """
        self.segment_size = segment_size
        self.grid_width, self.grid_height = grid_size
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate a new food item at a random position.
        
        The food position is chosen randomly within the game grid,
        ensuring it aligns with the grid segments.
        """
        # Calculate maximum valid coordinates based on grid size
        max_x = self.grid_width - self.segment_size
        max_y = self.grid_height - self.segment_size
        
        # Generate random position that aligns with grid segments
        x = random.randint(0, max_x // self.segment_size) * self.segment_size
        y = random.randint(0, max_y // self.segment_size) * self.segment_size
        
        self.position = (x, y)
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food item
        """
        return self.position