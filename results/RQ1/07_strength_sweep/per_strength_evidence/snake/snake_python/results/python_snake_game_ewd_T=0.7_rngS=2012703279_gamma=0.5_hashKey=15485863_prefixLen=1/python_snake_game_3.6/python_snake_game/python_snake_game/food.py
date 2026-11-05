"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food item in the Snake Game.
    
    The food appears at random positions on the game board
    and can be consumed by the snake to grow.
    """
    
    def __init__(self, board_width: int, board_height: int) -> None:
        """
        Initialize the Food with board dimensions.
        
        Args:
            board_width: The width of the game board
            board_height: The height of the game board
        """
        self._board_width: int = board_width
        self._board_height: int = board_height
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The coordinates of the food (x, y)
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate a new food item at a random position on the board.
        
        The position is chosen randomly within the bounds of the board.
        """
        # Generate random x and y coordinates within the board boundaries
        x = random.randint(0, self._board_width - 1)
        y = random.randint(0, self._board_height - 1)
        self._position = (x, y)