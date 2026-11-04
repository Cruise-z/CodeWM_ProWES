"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the Snake Game.
    
    The food is placed at random positions on the game grid
    and can be consumed by the snake to grow.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the Food with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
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
            Position of the food as (x, y).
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
        Generate new food at a random position that doesn't overlap with the snake.
        
        Args:
            snake_body: List of tuples representing the snake's body segments.
        """
        # Keep generating new positions until we find one not occupied by the snake
        while True:
            # Generate random position within grid bounds
            x = random.randint(0, self._grid_width - 1)
            y = random.randint(0, self._grid_height - 1)
            
            # Check if this position is already occupied by the snake
            if (x, y) not in snake_body:
                self._position = (x, y)
                self._is_eaten = False
                break
    
    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This method should be called when the snake eats the food.
        """
        self._is_eaten = True
    
    def reset(self) -> None:
        """
        Reset the food to an eaten state.
        
        This is typically called when resetting the game.
        """
        self._is_eaten = True