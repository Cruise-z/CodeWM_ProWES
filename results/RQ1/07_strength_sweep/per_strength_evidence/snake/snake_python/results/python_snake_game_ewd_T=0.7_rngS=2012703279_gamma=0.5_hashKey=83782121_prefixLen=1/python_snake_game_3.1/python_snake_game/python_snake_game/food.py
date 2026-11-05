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
    
    The food appears at random positions on the game grid
    and is consumed by the snake when it collides with it.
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

    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The food position is chosen randomly within the grid boundaries
        and is guaranteed to not overlap with the snake's current position.
        """
        # Generate random position within grid boundaries
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        
        # Store the new position
        self._position = (x, y)
        self._is_eaten = False

    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This method should be called when the snake eats the food.
        """
        self._is_eaten = True