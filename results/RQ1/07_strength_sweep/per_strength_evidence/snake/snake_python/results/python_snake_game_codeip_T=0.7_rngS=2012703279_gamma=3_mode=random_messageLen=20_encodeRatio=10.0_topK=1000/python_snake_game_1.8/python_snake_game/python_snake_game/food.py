"""
Food entity module for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    The food is a single point that the snake can eat to grow.
    It generates a new random position within the game boundaries.
    """
    
    def __init__(self, width: int = 20, height: int = 20):
        """
        Initialize the food with game dimensions.
        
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
        Generate a new random position for the food within the game boundaries.
        
        The position is chosen randomly within the grid defined by width and height.
        """
        self._position = (
            random.randint(0, self._width - 1),
            random.randint(0, self._height - 1)
        )
    
    def reset(self, width: int = 20, height: int = 20) -> None:
        """
        Reset the food to a new random position.
        
        Args:
            width: Width of the game area
            height: Height of the game area
        """
        self._width = width
        self._height = height
        self.generate_food()