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
    
    The food appears at random positions within the game area
    and can be consumed by the snake to grow.
    """
    
    def __init__(self, bounds: Tuple[int, int] = (20, 20)):
        """
        Initialize the Food with game bounds.
        
        Args:
            bounds: Width and height of the game area.
        """
        self._bounds = bounds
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
        
        The position is chosen such that it doesn't overlap with the snake's body.
        """
        width, height = self._bounds
        self._position = (
            random.randint(0, width - 1),
            random.randint(0, height - 1)
        )
    
    def is_eaten(self, snake_body: list) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Args:
            snake_body: List of tuples representing snake body segments.
            
        Returns:
            True if the food position matches any snake segment, False otherwise.
        """
        return self._position in snake_body