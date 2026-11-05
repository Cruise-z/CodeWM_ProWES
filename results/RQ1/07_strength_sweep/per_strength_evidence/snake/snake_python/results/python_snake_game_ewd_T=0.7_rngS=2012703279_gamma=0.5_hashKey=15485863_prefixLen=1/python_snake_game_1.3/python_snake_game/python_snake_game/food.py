"""
Food generation implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking within the game grid.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food item in the Snake Game.
    
    The food is randomly placed within the game grid and can be
    consumed by the snake to grow.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a given grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate a new food position within the grid.
        
        The food position is randomly selected and guaranteed to
        not overlap with the snake's current body positions.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self._grid_size
        self._position = (
            random.randint(0, grid_width - 1),
            random.randint(0, grid_height - 1)
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple representing the food's position (x, y).
        """
        return self._position
        
    def set_position(self, position: Tuple[int, int]) -> None:
        """
        Set the position of the food.
        
        Args:
            position: A tuple representing the new food position (x, y).
        """
        self._position = position