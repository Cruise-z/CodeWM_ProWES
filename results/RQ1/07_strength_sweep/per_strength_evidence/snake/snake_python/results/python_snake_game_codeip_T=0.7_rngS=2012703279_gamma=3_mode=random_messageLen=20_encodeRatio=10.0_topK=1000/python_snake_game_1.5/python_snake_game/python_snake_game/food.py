"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    The food is a single point that the snake can eat to grow.
    It generates a new position within the game boundaries when eaten.
    """
    
    def __init__(self, width: int, height: int, initial_position: Tuple[int, int] = (5, 5)):
        """
        Initialize the food with a given position and game boundaries.
        
        Args:
            width: Width of the game area.
            height: Height of the game area.
            initial_position: Initial position of the food (x, y).
        """
        self._width = width
        self._height = height
        self._position: Tuple[int, int] = initial_position
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) position of the food.
        """
        return self._position
    
    def generate_food(self, snake_body: list) -> None:
        """
        Generate new food at a random position that doesn't collide with the snake.
        
        Args:
            snake_body: List of (x, y) tuples representing the snake's body segments.
        """
        # Keep generating until we find a position not occupied by the snake
        while True:
            # Generate random position within game boundaries
            new_x = random.randint(0, self._width - 1)
            new_y = random.randint(0, self._height - 1)
            new_position = (new_x, new_y)
            
            # Check if this position overlaps with any snake segment
            if new_position not in snake_body:
                self._position = new_position
                break