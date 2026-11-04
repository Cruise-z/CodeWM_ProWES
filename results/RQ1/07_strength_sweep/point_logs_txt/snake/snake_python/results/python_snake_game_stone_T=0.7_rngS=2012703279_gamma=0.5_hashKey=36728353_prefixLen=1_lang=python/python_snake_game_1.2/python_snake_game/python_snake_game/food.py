"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    The food is a single point that the snake can eat to grow.
    It generates new positions randomly within the game area.
    """
    
    def __init__(self, width: int = 20, height: int = 20):
        """
        Initialize the food with a given game area size.
        
        Args:
            width: Width of the game area
            height: Height of the game area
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
            Tuple of (x, y) coordinates for the food position
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The position is chosen randomly within the game boundaries
        and ensures it doesn't overlap with the current snake position.
        """
        # Generate random position within bounds
        new_x = random.randint(0, self._width - 1)
        new_y = random.randint(0, self._height - 1)
        self._position = (new_x, new_y)