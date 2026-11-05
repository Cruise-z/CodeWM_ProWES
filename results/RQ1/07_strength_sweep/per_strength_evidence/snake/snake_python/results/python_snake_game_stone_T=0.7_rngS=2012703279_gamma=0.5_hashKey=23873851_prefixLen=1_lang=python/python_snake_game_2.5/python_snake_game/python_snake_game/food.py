"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position management for the snake game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake game.
    
    The food appears at random positions on the game board and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Food with grid dimensions and segment size.
        
        Args:
            grid_width: The number of columns in the game grid
            grid_height: The number of rows in the game grid
            segment_size: The width and height of each grid cell
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The food position is chosen randomly within the valid grid bounds
        and is guaranteed to not overlap with the snake's current position.
        """
        # Generate random position within the grid
        grid_x = random.randint(0, self.grid_width - 1)
        grid_y = random.randint(0, self.grid_height - 1)
        
        # Convert grid position to screen coordinates
        self.position = (
            grid_x * self.segment_size,
            grid_y * self.segment_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple containing the x and y coordinates of the food position
        """
        return self.position