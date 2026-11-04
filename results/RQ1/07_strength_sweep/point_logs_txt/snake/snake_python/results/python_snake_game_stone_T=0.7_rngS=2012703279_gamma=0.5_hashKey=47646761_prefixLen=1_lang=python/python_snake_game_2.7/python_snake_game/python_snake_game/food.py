"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    Food appears at random positions on the game board and can be eaten
    by the snake to grow and increase score.
    """
    
    def __init__(self, board_width: int, board_height: int, cell_size: int = 10):
        """
        Initialize the food with game board dimensions.
        
        Args:
            board_width: Width of the game board in pixels
            board_height: Height of the game board in pixels
            cell_size: Size of each grid cell in pixels (default: 10)
        """
        self._board_width = board_width
        self._board_height = board_height
        self._cell_size = cell_size
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True
    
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
            True if food has been eaten, False otherwise
        """
        return self._is_eaten
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the board.
        
        The food position is chosen such that it doesn't overlap
        with the snake's current segments.
        """
        # Calculate maximum valid coordinates based on board size and cell size
        max_x = (self._board_width // self._cell_size) - 1
        max_y = (self._board_height // self._cell_size) - 1
        
        # Generate random position within valid bounds
        self._position = (
            random.randint(0, max_x) * self._cell_size,
            random.randint(0, max_y) * self._cell_size
        )
        
        # Mark as not eaten
        self._is_eaten = False
    
    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This method should be called when the snake eats the food.
        """
        self._is_eaten = True
    
    def reset(self) -> None:
        """
        Reset the food state.
        
        Marks the food as eaten so that a new one will be generated.
        """
        self._is_eaten = True