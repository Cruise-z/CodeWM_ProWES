"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking within the game.
"""

import random
from typing import Tuple
from dataclasses import dataclass


@dataclass
class Position:
    """Represents a position on the game grid."""
    x: int
    y: int


class Food:
    """Represents the food in the game."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the food with a random position.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = Position(0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Position:
        """
        Get the current position of the food.
        
        Returns:
            Position: The position of the food.
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The food position is chosen randomly within the grid boundaries
        and avoids overlapping with the snake's body.
        """
        self._position = Position(
            random.randint(0, self._grid_width - 1),
            random.randint(0, self._grid_height - 1)
        )
    
    def generate_food(self, snake_body: list) -> None:
        """
        Generate new food position, avoiding snake body positions.
        
        Args:
            snake_body: List of Position objects representing snake body segments.
        """
        # Keep generating until we find a position not occupied by the snake
        while True:
            self._generate_food()
            if self._position not in snake_body:
                break