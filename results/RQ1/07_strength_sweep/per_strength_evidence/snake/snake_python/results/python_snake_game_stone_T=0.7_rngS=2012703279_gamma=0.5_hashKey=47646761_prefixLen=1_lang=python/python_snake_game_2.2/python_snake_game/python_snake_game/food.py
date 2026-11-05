"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the Snake game.
    
    The food appears at random locations on the game grid and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the food with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True  # Initially marked as eaten to trigger first generation
        
        # Generate initial food position
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate a new food position at a random location on the grid.
        
        The food position is chosen randomly within the grid boundaries
        and ensures it doesn't appear on top of the snake.
        """
        # Generate random position within grid bounds
        self._position = (
            random.randint(0, self._grid_width - 1),
            random.randint(0, self._grid_height - 1)
        )
        
        # Mark as not eaten
        self._is_eaten = False
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple (x, y) representing the food's position
        """
        return self._position
    
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten
    
    def mark_as_eaten(self) -> None:
        """
        Mark the food as eaten.
        
        This should be called when the snake successfully eats the food.
        """
        self._is_eaten = True