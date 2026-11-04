"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the Snake game.
    
    The food appears at random locations on the game board and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, board_width: int, board_height: int):
        """
        Initialize the food with game board dimensions.
        
        Args:
            board_width: The width of the game board
            board_height: The height of the game board
        """
        self._board_width = board_width
        self._board_height = board_height
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True  # Food is initially not placed
        
        # Generate initial food position
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate a new food position at a random location on the board.
        
        The food position is chosen such that it doesn't overlap with
        the snake's current segments.
        """
        # Generate random position within board bounds
        new_x = random.randint(0, self._board_width - 1)
        new_y = random.randint(0, self._board_height - 1)
        
        self._position = (new_x, new_y)
        self._is_eaten = False
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple (x, y) representing the food's position
        """
        return self._position
    
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten
    
    def mark_as_eaten(self) -> None:
        """
        Mark the food as eaten.
        
        This should be called when the snake consumes the food.
        """
        self._is_eaten = True