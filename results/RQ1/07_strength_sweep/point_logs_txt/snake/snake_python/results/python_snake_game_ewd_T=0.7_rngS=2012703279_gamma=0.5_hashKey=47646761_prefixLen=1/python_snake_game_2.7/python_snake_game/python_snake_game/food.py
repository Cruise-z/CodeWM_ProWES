"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food entity in the game.
    
    The food is placed at random positions on the game board
    and can be regenerated when consumed by the snake.
    """
    
    def __init__(self, screen_width: int, screen_height: int, grid_size: int = 20):
        """
        Initialize the food with game dimensions and grid size.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            grid_size: The size of the grid cells (default: 20)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate a new food position at a random location on the screen.
        
        The food position is constrained to the game grid and
        ensures it doesn't appear on the snake's current body.
        """
        # Calculate maximum positions based on screen dimensions and grid size
        max_x = self._screen_width // self._grid_size - 1
        max_y = self._screen_height // self._grid_size - 1
        
        # Generate random position within valid range
        self._position = (
            random.randint(0, max_x) * self._grid_size,
            random.randint(0, max_y) * self._grid_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self._position
        
    def regenerate_food(self, snake_body: list) -> None:
        """
        Regenerate food at a new position, avoiding snake body segments.
        
        Args:
            snake_body: List of tuples representing snake body segments
        """
        # Keep generating new positions until we find one not occupied by snake
        while True:
            self._generate_food()
            if self._position not in snake_body:
                break
                
    def is_eaten(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake head has eaten the food.
        
        Args:
            snake_head: The (x, y) coordinates of the snake head
            
        Returns:
            True if snake head position matches food position, False otherwise
        """
        return snake_head == self._position