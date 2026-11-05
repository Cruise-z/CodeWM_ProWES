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
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the food with a random position.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food's position.
        """
        return self._position
    
    def generate_food(self) -> Tuple[int, int]:
        """
        Generate a new random position for the food.
        
        Returns:
            Tuple (x, y) representing the new food position.
        """
        self._position = self._generate_food()
        return self._position
    
    def _generate_food(self) -> Tuple[int, int]:
        """
        Internal method to generate a random food position within the grid.
        
        Returns:
            Tuple (x, y) representing a valid food position.
        """
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        return (x, y)