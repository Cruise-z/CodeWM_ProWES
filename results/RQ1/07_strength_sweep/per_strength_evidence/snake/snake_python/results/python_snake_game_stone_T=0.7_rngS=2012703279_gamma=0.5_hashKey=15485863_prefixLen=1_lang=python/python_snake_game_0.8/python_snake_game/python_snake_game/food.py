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
    It generates a new position within the game area when eaten.
    """
    
    def __init__(self, width: int, height: int, initial_position: Tuple[int, int] = (5, 5)):
        """
        Initialize the Food with a given position and game area dimensions.
        
        Args:
            width: Width of the game area.
            height: Height of the game area.
            initial_position: Initial position of the food.
        """
        self._width = width
        self._height = height
        self._position = initial_position
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y).
        """
        return self._position
    
    def generate_food(self, snake_body: list) -> None:
        """
        Generate new food at a random position that doesn't overlap with the snake.
        
        Args:
            snake_body: List of tuples representing the snake's body segments.
        """
        # Keep generating until we find a non-overlapping position
        while True:
            # Generate random position within bounds
            new_x = random.randint(0, self._width - 1)
            new_y = random.randint(0, self._height - 1)
            new_position = (new_x, new_y)
            
            # Check if this position overlaps with snake body
            if new_position not in snake_body:
                self._position = new_position
                break