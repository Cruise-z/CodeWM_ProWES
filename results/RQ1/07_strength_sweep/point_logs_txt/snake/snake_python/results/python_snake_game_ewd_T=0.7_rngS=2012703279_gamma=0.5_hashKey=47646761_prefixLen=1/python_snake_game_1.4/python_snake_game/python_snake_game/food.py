"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the Snake game.
    
    The food appears at random positions on the game board and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, screen_width: int, screen_height: int, grid_size: int = 10):
        """
        Initialize the food with game dimensions and grid size.
        
        Args:
            screen_width: Width of the game screen in pixels.
            screen_height: Height of the game screen in pixels.
            grid_size: Size of the grid cells in pixels.
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate food at a random position on the game board.
        
        The food position is snapped to the grid and is guaranteed to be
        within the game boundaries.
        """
        # Calculate maximum valid positions based on grid size and screen dimensions
        max_x = (self._screen_width // self._grid_size) - 1
        max_y = (self._screen_height // self._grid_size) - 1
        
        # Generate random coordinates within valid range
        random_x = random.randint(0, max_x)
        random_y = random.randint(0, max_y)
        
        # Snap to grid and set position
        self._position = (
            random_x * self._grid_size,
            random_y * self._grid_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food.
        """
        return self._position
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method should be called when the snake eats the current food.
        """
        self._generate_food()