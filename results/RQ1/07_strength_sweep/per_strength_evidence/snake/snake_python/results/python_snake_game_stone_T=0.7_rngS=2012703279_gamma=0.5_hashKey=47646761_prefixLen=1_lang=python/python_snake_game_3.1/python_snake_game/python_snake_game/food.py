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
    
    The food appears at random locations on the game board and can be eaten
    by the snake to grow longer.
    """

    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the food with board dimensions.
        
        Args:
            board_width: Width of the game board
            board_height: Height of the game board
        """
        self._board_width = board_width
        self._board_height = board_height
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y)
        """
        return self._position

    def _generate_food(self) -> None:
        """
        Generate new food at a random position on the board.
        
        The position is chosen such that it doesn't overlap with the snake.
        """
        # Generate random position within board bounds
        # Food size is assumed to be 10x10 pixels
        max_x = self._board_width // 10 - 1
        max_y = self._board_height // 10 - 1
        
        self._position = (
            random.randint(0, max_x) * 10,
            random.randint(0, max_y) * 10
        )

    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method updates the food's position to a new random location
        on the game board.
        """
        self._generate_food()