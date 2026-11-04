"""
Food entity module for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    The food is a single entity that appears at random positions
    within the game area and can be consumed by the snake.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a given grid size.
        
        Args:
            grid_size: The dimensions of the game grid as (width, height).
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten: bool = True

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food position.
        """
        return self._position

    @property
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise.
        """
        return self._is_eaten

    def generate_food(self, snake_body: list) -> None:
        """
        Generate new food at a random position that is not occupied by the snake.
        
        Args:
            snake_body: List of (x, y) tuples representing the snake body segments.
        """
        # Keep generating until we find a position not occupied by the snake
        while True:
            x = random.randint(0, self._grid_size[0] - 1)
            y = random.randint(0, self._grid_size[1] - 1)
            new_position = (x, y)
            
            # Check if the new position overlaps with any snake segment
            if new_position not in snake_body:
                self._position = new_position
                self._is_eaten = False
                break

    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This method should be called when the snake eats the food.
        """
        self._is_eaten = True