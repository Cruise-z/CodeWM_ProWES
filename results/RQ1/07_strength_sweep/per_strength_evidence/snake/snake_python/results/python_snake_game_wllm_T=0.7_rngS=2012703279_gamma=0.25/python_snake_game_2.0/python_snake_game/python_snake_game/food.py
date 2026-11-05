"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking.
"""

import random
from typing import Tuple


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, grid_width: int, grid_height: int, initial_position: Tuple[int, int] = None):
        """
        Initialize the food with a grid size and optional initial position.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            initial_position: Optional initial position for the food.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = initial_position
        
        # If no initial position provided, generate one
        if self._position is None:
            self.generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food position.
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
        Check if the snake head has eaten the food.
        
        Args:
            snake_head: Tuple (x, y) representing the snake's head position.
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise.
        """
        return snake_head == self._position
    
    def reset(self, snake_segments: list) -> None:
        """
        Reset the food position, ensuring it doesn't overlap with the snake.
        
        Args:
            snake_segments: List of tuples representing snake segments.
        """
        # Keep generating new positions until we find one not occupied by the snake
        while True:
            self.generate_food()
            if self._position not in snake_segments:
                break