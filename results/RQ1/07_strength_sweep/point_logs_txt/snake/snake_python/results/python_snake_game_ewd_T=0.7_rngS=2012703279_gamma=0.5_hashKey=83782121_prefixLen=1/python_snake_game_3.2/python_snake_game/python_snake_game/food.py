"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles food generation
and position management for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    Food appears at random positions on the game grid and can be eaten
    by the snake to grow and increase score.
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
            Position of the food as (x, y)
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
        Generate new food at a random position that doesn't overlap with snake.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating until we find a position not occupied by snake
        while True:
            # Generate random position within grid boundaries
            x = random.randint(0, self._grid_width - 1)
            y = random.randint(0, self._grid_height - 1)
            
            # Check if this position is already occupied by snake
            if (x, y) not in snake_segments:
                self._position = (x, y)
                self._is_eaten = False
                break

    def mark_eaten(self) -> None:
        """
        Mark the food as eaten.
        
        This should be called when the snake consumes the food.
        """
        self._is_eaten = True

    def reset(self) -> None:
        """
        Reset the food to eaten state.
        
        This is useful for restarting the game.
        """
        self._is_eaten = True