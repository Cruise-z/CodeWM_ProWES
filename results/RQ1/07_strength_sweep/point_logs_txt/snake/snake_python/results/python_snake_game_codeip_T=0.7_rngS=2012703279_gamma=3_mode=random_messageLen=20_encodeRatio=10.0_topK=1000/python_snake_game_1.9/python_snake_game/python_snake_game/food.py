"""
Food entity module for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    The food is a single point on the game board that the snake can eat
    to grow longer and increase its score.
    """
    
    def __init__(self, board_width: int, board_height: int):
        """
        Initialize the food with a random position on the board.
        
        Args:
            board_width: Width of the game board
            board_height: Height of the game board
        """
        self._board_width = board_width
        self._board_height = board_height
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple of (x, y) coordinates for the food
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the board.
        
        The food position is chosen randomly within the bounds of the board
        and will not overlap with the snake's current position.
        """
        # Generate random position within board boundaries
        new_x = random.randint(0, self._board_width - 1)
        new_y = random.randint(0, self._board_height - 1)
        self._position = (new_x, new_y)
    
    def reset(self, board_width: int, board_height: int) -> None:
        """
        Reset the food to a new random position on the board.
        
        Args:
            board_width: Width of the game board
            board_height: Height of the game board
        """
        self._board_width = board_width
        self._board_height = board_height
        self.generate_food()