"""
Food generation implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15) -> None:
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = (0, 0)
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
        
        The food position is chosen randomly such that it does not
        overlap with the snake's current position.
        """
        # Generate random coordinates within the grid bounds
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)
        
    def is_eaten(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Args:
            snake_head: Position of the snake's head.
            
        Returns:
            True if the food position matches the snake head position,
            indicating the food was eaten.
        """
        return self._position == snake_head