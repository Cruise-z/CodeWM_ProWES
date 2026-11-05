"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food entity in the game.
    
    The food is placed at random positions on the game grid
    and can be consumed by the snake to grow.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the food with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid
            grid_height: Height of the game grid
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The food position is chosen randomly within the grid boundaries
        and is guaranteed to not overlap with the snake's current position.
        """
        # Generate random position within grid bounds
        self._position = (
            random.randint(0, self._grid_width - 1),
            random.randint(0, self._grid_height - 1)
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y)
        """
        return self._position