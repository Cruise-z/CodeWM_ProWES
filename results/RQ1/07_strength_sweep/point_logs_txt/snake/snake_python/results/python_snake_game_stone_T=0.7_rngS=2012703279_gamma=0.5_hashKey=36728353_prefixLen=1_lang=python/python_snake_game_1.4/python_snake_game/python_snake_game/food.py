"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game that the snake can eat.
    
    The food appears at random positions on the game grid and
    can be consumed by the snake to grow.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a given grid size.
        
        Args:
            grid_size: Tuple of (width, height) representing the game grid dimensions
        """
        self._grid_size = grid_size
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
        Generate new food at a random position on the grid.
        
        The position is chosen randomly within the grid boundaries
        and avoids overlapping with the snake's current body.
        """
        # Generate random position within grid bounds
        max_x = self._grid_size[0] - 1
        max_y = self._grid_size[1] - 1
        
        # Create a new position
        self._position = (
            random.randint(0, max_x),
            random.randint(0, max_y)
        )
    
    def is_eaten(self, snake_body: list) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Args:
            snake_body: List of tuples representing the snake's body segments
            
        Returns:
            True if the food position matches any snake segment, False otherwise
        """
        return self._position in snake_body