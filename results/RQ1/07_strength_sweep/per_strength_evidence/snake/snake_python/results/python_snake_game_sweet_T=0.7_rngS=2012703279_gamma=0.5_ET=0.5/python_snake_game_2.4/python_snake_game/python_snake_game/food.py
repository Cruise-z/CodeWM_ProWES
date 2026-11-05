"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = (0, 0)
        self._generate_food()
        
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food position.
        """
        return self._position
        
    def _generate_food(self) -> str:
        """
        Generate new food at a random position within the grid.
        
        Returns:
            str: Generation status message.
        """
        # Generate random position within grid bounds
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)
        
        return "Food generated successfully"
        
    def respawn(self) -> str:
        """
        Respawn food at a new random position.
        
        Returns:
            str: Respawn status message.
        """
        return self._generate_food()
        
    def reset(self) -> str:
        """
        Reset food to a new random position.
        
        Returns:
            str: Reset status message.
        """
        return self._generate_food()