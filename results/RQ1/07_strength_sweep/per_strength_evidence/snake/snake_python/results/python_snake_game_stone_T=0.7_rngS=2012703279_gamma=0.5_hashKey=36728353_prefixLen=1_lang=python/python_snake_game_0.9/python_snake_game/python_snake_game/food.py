"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food item in the game.
    
    The food is a single item that appears at random positions
    on the game grid and can be eaten by the snake.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the food with a random position.
        
        Args:
            grid_width: Width of the game grid
            grid_height: Height of the game grid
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
            Tuple of (x, y) coordinates for the food position
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The new position is guaranteed to not overlap with the current
        snake position (this is handled by the game orchestration).
        """
        self._position = (
            random.randint(0, self._grid_width - 1),
            random.randint(0, self._grid_height - 1)
        )