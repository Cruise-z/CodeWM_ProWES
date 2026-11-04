"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents a food item in the game.
    
    Food items are randomly generated within the game boundaries
    and consumed by the snake to grow.
    """

    def __init__(self, grid_width: int = 50, grid_height: int = 50):
        """
        Initialize the food with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten: bool = True

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) position of the food
        """
        return self._position

    @property
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten

    def generate_food(self, snake_segments: list) -> None:
        """
        Generate a new food item at a random position.
        
        The food will not be generated on top of any snake segment.
        
        Args:
            snake_segments: List of (x, y) positions representing snake segments
        """
        # Create a set of occupied positions for quick lookup
        occupied_positions = set(snake_segments)
        
        # Keep generating new positions until we find an empty one
        while True:
            # Generate random position within grid boundaries
            x = random.randint(0, self._grid_width - 1)
            y = random.randint(0, self._grid_height - 1)
            
            # Check if this position is already occupied
            if (x, y) not in occupied_positions:
                self._position = (x, y)
                self._is_eaten = False
                break