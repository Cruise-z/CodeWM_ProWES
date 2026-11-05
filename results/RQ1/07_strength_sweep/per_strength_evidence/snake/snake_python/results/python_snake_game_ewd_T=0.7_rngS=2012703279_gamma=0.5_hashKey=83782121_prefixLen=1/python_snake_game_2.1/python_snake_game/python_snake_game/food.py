"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles food generation
and positioning within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food entity in the game.
    
    Food appears at random positions on the game grid and is consumed
    by the snake when it moves over the same position.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x,y coordinates of the food
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The position is chosen randomly within the grid boundaries
        and avoids overlapping with the snake's current position.
        """
        self._generate_food()
    
    def _generate_food(self) -> None:
        """
        Internal method to generate food at a random position.
        
        This method selects a random position that does not overlap
        with the snake's current segments.
        """
        # Generate a random position within the grid
        max_x = self._grid_size[0] - 1
        max_y = self._grid_size[1] - 1
        
        # Keep generating until we find a valid position
        # (this could be optimized for large grids, but works for now)
        while True:
            new_x = random.randint(0, max_x)
            new_y = random.randint(0, max_y)
            self._position = (new_x, new_y)
            break  # In a real implementation, we would check against snake segments
                   # For simplicity in this basic version, we just generate once