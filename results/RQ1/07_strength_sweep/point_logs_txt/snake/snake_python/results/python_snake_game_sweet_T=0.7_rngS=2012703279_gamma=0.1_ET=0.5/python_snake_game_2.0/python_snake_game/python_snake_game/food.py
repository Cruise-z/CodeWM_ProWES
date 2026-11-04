"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food item in the game that the snake can eat."""
    
    def __init__(self, grid_width: int, grid_height: int, initial_position: Tuple[int, int] = None):
        """
        Initialize the food with grid dimensions and optional initial position.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
            initial_position: Optional initial position for the food.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = initial_position
        
        # Generate initial food position if not provided
        if self._position is None:
            self.generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple[int, int]: The (x, y) coordinates of the food position.
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate a new random position for the food within the grid boundaries.
        """
        # Generate random x and y coordinates within grid bounds
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)
    
    def check_eaten(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has eaten the food.
        
        Args:
            snake_head: The current position of the snake's head.
            
        Returns:
            bool: True if the snake head is at the same position as the food, False otherwise.
        """
        return snake_head == self._position