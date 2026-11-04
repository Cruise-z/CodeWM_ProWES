"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food entity in the game."""
    
    def __init__(self, grid_width: int, grid_height: int, initial_position: Tuple[int, int] = None):
        """
        Initialize the food with grid dimensions and optional initial position.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            initial_position: Optional initial position (x, y) for the food.
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        
        if initial_position is None:
            self.position = self._generate_random_position()
        else:
            self.position = initial_position
    
    def _generate_random_position(self) -> Tuple[int, int]:
        """
        Generate a random position within the grid boundaries.
        
        Returns:
            Tuple (x, y) representing a random valid position.
        """
        x = random.randint(0, self.grid_width - 1)
        y = random.randint(0, self.grid_height - 1)
        return (x, y)
    
    def generate_food(self, snake_body: list) -> None:
        """
        Generate new food at a random position that doesn't collide with the snake.
        
        Args:
            snake_body: List of tuples representing the snake's body positions.
        """
        # Keep generating new positions until we find one not occupied by the snake
        while True:
            new_position = self._generate_random_position()
            if new_position not in snake_body:
                self.position = new_position
                break
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food position.
        """
        return self.position