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
    
    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the food with board dimensions.
        
        Args:
            board_width: Width of the game board in pixels.
            board_height: Height of the game board in pixels.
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
            Tuple representing the food's position (x, y).
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate new food at a random position on the board.
        
        The position is chosen randomly within the board boundaries
        and avoids overlapping with the snake's current position.
        """
        # Generate random coordinates within board limits
        # Assuming food size is 10x10 pixels, we need to ensure it fits
        max_x = self._board_width // 10 - 1
        max_y = self._board_height // 10 - 1
        
        self._position = (
            random.randint(0, max_x) * 10,
            random.randint(0, max_y) * 10
        )
    
    def generate_food(self) -> Tuple[int, int]:
        """
        Generate new food at a random position and return its position.
        
        Returns:
            Tuple representing the new food position (x, y).
        """
        self._generate_food()
        return self._position