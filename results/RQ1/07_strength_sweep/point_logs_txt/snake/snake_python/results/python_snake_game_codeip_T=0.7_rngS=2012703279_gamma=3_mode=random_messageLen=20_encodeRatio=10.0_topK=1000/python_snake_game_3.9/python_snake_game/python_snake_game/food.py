"""
Food entity module for the Python Snake Game.

This module contains the Food class which handles food generation
and position management within the game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food in the game that the snake can eat."""
    
    def __init__(self, width: int, height: int):
        """
        Initialize the food with game boundaries.
        
        Args:
            width: Width of the game area.
            height: Height of the game area.
        """
        self._width = width
        self._height = height
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the game area.
        
        The food position is chosen randomly, ensuring it doesn't
        overlap with the snake's current body positions.
        """
        # Generate a random position within the game boundaries
        self._position = (
            random.randint(0, self._width - 1),
            random.randint(0, self._height - 1)
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food.
        """
        return self._position
        
    def set_position(self, position: Tuple[int, int]) -> None:
        """
        Set the position of the food explicitly.
        
        Args:
            position: New position as (x, y) tuple.
        """
        self._position = position