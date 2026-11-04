"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking.
"""

import random
from typing import Tuple


class Food:
    """Represents the food in the game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food position.
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        """
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)
    
    def check_eaten(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake head has eaten the food.
        
        Args:
            snake_head: Tuple (x, y) representing the snake's head position.
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise.
        """
        return snake_head == self._position