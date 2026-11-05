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
        self._generate_food()
    
    def _generate_food(self) -> None:
        """
        Generate food at a random position on the game board.
        
        The food position is chosen randomly within the board boundaries.
        """
        # Generate random x and y coordinates within the board dimensions
        x = random.randint(0, self._board_width - 1)
        y = random.randint(0, self._board_height - 1)
        self._position = (x, y)
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple (x, y) representing the food's position
        """
        return self._position
    
    def regenerate(self, snake_segments: list) -> None:
        """
        Regenerate food at a new position, avoiding snake segments.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating new positions until we find one not occupied by the snake
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break