"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the food with a random position within the grid.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = self._generate_food()
        
    def _generate_food(self) -> Tuple[int, int]:
        """
        Generate a random position for the food within the grid.
        
        Returns:
            Tuple (x, y) representing the food position.
        """
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        return (x, y)
        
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
        Generate new food at a random position.
        """
        self._position = self._generate_food()
        
    def check_eaten(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake head has eaten the food.
        
        Args:
            snake_head: Tuple (x, y) representing the snake head position.
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise.
        """
        return snake_head == self._position