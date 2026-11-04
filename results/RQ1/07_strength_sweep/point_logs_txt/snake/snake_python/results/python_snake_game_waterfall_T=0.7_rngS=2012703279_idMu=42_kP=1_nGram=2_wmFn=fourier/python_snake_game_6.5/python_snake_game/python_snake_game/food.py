"""
Food generation implementation for the Snake Game.

This module defines the Food class which handles the generation and 
positioning of food items for the snake to consume.
"""

import random
from typing import Tuple


class Food:
    """
    Represents a food item in the Snake Game.
    
    The food item appears at random locations on the game grid and can be 
    consumed by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize a new Food instance.
        
        Args:
            grid_width: The width of the game grid in cells.
            grid_height: The height of the game grid in cells.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food item.
        
        Returns:
            The (x, y) coordinates of the food item.
        """
        return self._position
    
    @property
    def is_eaten(self) -> bool:
        """
        Check if the food item has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise.
        """
        return self._is_eaten
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate a new food item at a random location that doesn't overlap 
        with the snake's current segments.
        
        Args:
            snake_segments: A list of tuples representing the snake's body segments.
        """
        if not self._is_eaten:
            return
            
        # Keep generating new positions until we find one not occupied by snake
        while True:
            # Generate random position within grid bounds
            x = random.randint(0, self._grid_width - 1)
            y = random.randint(0, self._grid_height - 1)
            
            # Check if this position overlaps with any snake segment
            if (x, y) not in snake_segments:
                self._position = (x, y)
                self._is_eaten = False
                break