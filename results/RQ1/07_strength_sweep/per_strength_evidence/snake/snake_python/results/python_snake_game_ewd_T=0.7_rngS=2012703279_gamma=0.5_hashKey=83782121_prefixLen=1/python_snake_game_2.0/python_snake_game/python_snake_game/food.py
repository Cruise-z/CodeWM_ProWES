"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles food generation
and positioning within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food entity in the game.
    
    Food appears at random positions on the game grid and is consumed
    by the snake when it moves over the same position.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True  # Initially marked as eaten so it generates on first call
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x,y coordinates of the food
        """
        return self._position
    
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position that doesn't collide with the snake.
        
        Args:
            snake_segments: List of tuples representing snake segments positions
        """
        # Keep generating until we find a position not occupied by the snake
        while True:
            # Generate random position within grid boundaries
            x = random.randint(0, self._grid_size[0] - 1)
            y = random.randint(0, self._grid_size[1] - 1)
            
            # Check if this position collides with any snake segment
            if (x, y) not in snake_segments:
                self._position = (x, y)
                self._is_eaten = False
                break