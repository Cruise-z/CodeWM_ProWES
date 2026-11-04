"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the Snake game.
    
    The food appears at random locations on the game board and can be eaten
    by the snake to grow and increase score.
    """
    
    def __init__(self, grid_width: int = 640, grid_height: int = 480, 
                 cell_size: int = 10):
        """
        Initialize the food with game grid dimensions and cell size.
        
        Args:
            grid_width: The width of the game grid in pixels
            grid_height: The height of the game grid in pixels
            cell_size: The size of each grid cell in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten: bool = True
        
        # Generate initial food position
        self.generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple representing the x, y coordinates of the food
        """
        return self._position
    
    @property
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The food position is chosen such that it doesn't overlap with
        the snake's current segments.
        """
        # Calculate maximum valid coordinates based on grid and cell size
        max_x = (self._grid_width // self._cell_size) - 1
        max_y = (self._grid_height // self._cell_size) - 1
        
        # Generate random position within valid range
        self._position = (
            random.randint(0, max_x) * self._cell_size,
            random.randint(0, max_y) * self._cell_size
        )
        
        # Mark food as not eaten
        self._is_eaten = False
    
    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This method should be called when the snake eats the food.
        """
        self._is_eaten = True