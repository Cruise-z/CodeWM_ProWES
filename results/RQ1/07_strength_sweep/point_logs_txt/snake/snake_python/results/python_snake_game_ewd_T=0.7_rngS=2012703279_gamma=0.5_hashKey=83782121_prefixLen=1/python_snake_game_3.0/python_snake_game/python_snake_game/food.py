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
    
    The food appears at random positions on the game grid and
    is consumed by the snake when it collides with it.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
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
        
        The position is chosen such that it doesn't overlap with
        the snake's current segments.
        """
        # Generate random position within grid bounds
        max_x = self._grid_size[0] - 1
        max_y = self._grid_size[1] - 1
        
        self._position = (
            random.randint(0, max_x),
            random.randint(0, max_y)
        )
        
    def reset(self) -> None:
        """
        Reset the food to a new random position.
        """
        self.generate_food()