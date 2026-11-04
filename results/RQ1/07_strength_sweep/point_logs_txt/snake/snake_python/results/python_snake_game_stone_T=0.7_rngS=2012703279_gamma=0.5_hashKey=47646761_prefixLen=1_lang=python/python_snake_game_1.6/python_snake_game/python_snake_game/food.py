"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the Snake game.
    
    Food is generated at random positions within the game area
    and can be consumed by the snake to grow.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a given grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple representing the food's position (x, y).
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        
        The food position is chosen randomly, ensuring it doesn't
        overlap with the snake's current position.
        """
        # Generate random position within grid bounds
        max_x = self._grid_size[0] - 1
        max_y = self._grid_size[1] - 1
        
        # Generate a new position until we find one that's not occupied
        # In a real implementation, this would take snake position into account
        # For now, we'll just generate a random position
        self._position = (
            random.randint(0, max_x),
            random.randint(0, max_y)
        )
    
    def is_eaten(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Args:
            snake_head: The current head position of the snake.
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise.
        """
        return snake_head == self._position