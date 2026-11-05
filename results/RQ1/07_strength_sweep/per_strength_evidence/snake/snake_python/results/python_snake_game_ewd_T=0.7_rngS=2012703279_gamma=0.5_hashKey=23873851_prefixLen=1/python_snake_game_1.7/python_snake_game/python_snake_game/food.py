"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position management for the snake game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food in the game that the snake can eat."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the food with a random position on the grid.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food position.
        """
        return self._position
    
    def _generate_food(self) -> Tuple[int, int]:
        """
        Generate a new random position for the food.
        
        Returns:
            Tuple (x, y) representing the new food position.
        """
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        return (x, y)
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        """
        self._position = self._generate_food()
    
    def reset(self, grid_width: int, grid_height: int) -> None:
        """
        Reset the food with a new grid size and generate new position.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = self._generate_food()