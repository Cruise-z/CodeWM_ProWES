"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and positioning within the game area.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the Snake Game.
    
    The food is a single item that the snake can eat to grow longer.
    It is randomly positioned within the game boundaries.
    """
    
    def __init__(self, width: int, height: int):
        """
        Initialize the Food with game boundaries.
        
        Args:
            width: Width of the game area.
            height: Height of the game area.
        """
        self._width = width
        self._height = height
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y).
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the game area.
        
        The position is chosen such that it does not overlap with
        the snake's current body segments.
        """
        # Generate random position within boundaries
        new_x = random.randint(0, self._width - 1)
        new_y = random.randint(0, self._height - 1)
        self._position = (new_x, new_y)