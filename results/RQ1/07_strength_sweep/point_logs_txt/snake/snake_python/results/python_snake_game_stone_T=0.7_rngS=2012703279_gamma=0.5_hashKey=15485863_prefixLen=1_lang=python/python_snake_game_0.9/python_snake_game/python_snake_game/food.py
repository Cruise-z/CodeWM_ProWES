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
    
    The food is a single item that the snake can eat to grow.
    It generates a random position within the game area.
    """
    
    def __init__(self, width: int, height: int):
        """
        Initialize the Food with game dimensions.
        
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
        Generate a new random position for the food.
        
        The position is chosen randomly within the game area boundaries.
        """
        self._position = (
            random.randint(0, self._width - 1),
            random.randint(0, self._height - 1)
        )
    
    def is_eaten(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Args:
            snake_head: Current position of the snake's head.
            
        Returns:
            True if the food position matches the snake's head position, False otherwise.
        """
        return self._position == snake_head