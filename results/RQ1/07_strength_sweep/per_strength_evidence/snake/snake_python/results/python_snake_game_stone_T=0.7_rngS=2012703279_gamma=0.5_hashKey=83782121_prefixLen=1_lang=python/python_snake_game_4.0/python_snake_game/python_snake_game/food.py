"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items for the snake to consume.
"""

import random
from typing import Tuple


class Food:
    """
    Represents a food item in the game.
    
    Food items are randomly generated within the game boundaries
    and consumed by the snake to grow in size.
    """

    def __init__(self, grid_size: int = 10, window_width: int = 800, window_height: int = 600):
        """
        Initialize the food with game parameters.
        
        Args:
            grid_size: The size of each grid cell in pixels
            window_width: The width of the game window in pixels
            window_height: The height of the game window in pixels
        """
        self._grid_size = grid_size
        self._window_width = window_width
        self._window_height = window_height
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True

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
            snake_segments: List of (x, y) tuples representing snake segments
        """
        # Create a set of snake positions for faster lookup
        snake_positions = set(snake_segments)
        
        # Keep generating new positions until we find one not occupied by snake
        while True:
            # Generate random position within window boundaries
            x = random.randint(0, (self._window_width - self._grid_size) // self._grid_size) * self._grid_size
            y = random.randint(0, (self._window_height - self._grid_size) // self._grid_size) * self._grid_size
            
            # Check if this position is already occupied by snake
            if (x, y) not in snake_positions:
                self._position = (x, y)
                self._is_eaten = False
                break