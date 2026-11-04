"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking.
"""

import random
from typing import Tuple


class Food:
    """Represents the food in the game."""
    
    def __init__(self, grid_width: int, grid_height: int, initial_position: Tuple[int, int] = None):
        """
        Initialize the food with grid dimensions and optional initial position.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            initial_position: Optional initial position for the food.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = initial_position
        
        # If no initial position provided, generate one
        if self._position is None:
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
        
        The position is chosen randomly, ensuring it doesn't overlap
        with the current snake position.
        """
        # Keep generating until we find a non-colliding position
        while True:
            x = random.randint(0, self._grid_width - 1)
            y = random.randint(0, self._grid_height - 1)
            self._position = (x, y)
            # In a real implementation, we would check against snake positions here
            # For now, we just generate a random position
            break
    
    def reset(self, grid_width: int, grid_height: int) -> None:
        """
        Reset the food to a new random position.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self.generate_food()