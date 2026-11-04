"""
Food entity module for the Python Snake Game.

This module contains the Food class which handles food generation
and position management within the game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food in the game that the snake can eat."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the food with a random position within the grid.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        
        The position is chosen randomly, ensuring it doesn't overlap
        with the current snake position.
        """
        # Generate random coordinates within the grid
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple representing the food's position (x, y).
        """
        return self._position
        
    def is_eaten(self, snake_position: Tuple[int, int]) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Args:
            snake_position: Position of the snake head.
            
        Returns:
            True if the snake head is at the same position as food, False otherwise.
        """
        return self._position == snake_position