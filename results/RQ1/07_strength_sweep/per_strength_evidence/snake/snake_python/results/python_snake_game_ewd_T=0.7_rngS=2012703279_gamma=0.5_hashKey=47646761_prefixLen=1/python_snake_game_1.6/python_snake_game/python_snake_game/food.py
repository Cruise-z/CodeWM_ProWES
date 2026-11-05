"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food entity in the game.
    
    Food appears at random positions on the game grid and can be consumed
    by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int = 800, grid_height: int = 600, cell_size: int = 10):
        """
        Initialize the food with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in pixels
            grid_height: Height of the game grid in pixels
            cell_size: Size of each grid cell in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate food at a random position within the grid.
        
        The position is chosen such that it aligns with the grid cells
        and does not overlap with the snake's current position.
        """
        # Calculate maximum valid coordinates based on grid size and cell size
        max_x = self._grid_width - self._cell_size
        max_y = self._grid_height - self._cell_size
        
        # Generate random coordinates that are multiples of cell size
        self._position = (
            random.randint(0, max_x // self._cell_size) * self._cell_size,
            random.randint(0, max_y // self._cell_size) * self._cell_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple representing the (x, y) coordinates of the food
        """
        return self._position
        
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food position, avoiding snake segments.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            
            # Check if food position overlaps with any snake segment
            if self._position not in snake_segments:
                break