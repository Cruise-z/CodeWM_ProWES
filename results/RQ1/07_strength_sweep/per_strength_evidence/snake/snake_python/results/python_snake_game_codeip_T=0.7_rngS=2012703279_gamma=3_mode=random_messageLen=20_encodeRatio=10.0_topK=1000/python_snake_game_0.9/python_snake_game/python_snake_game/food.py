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
    """Food entity that generates and tracks food position in the game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the food with a random position on the grid.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Position = self._generate_food()
    
    @property
    def position(self) -> Position:
        """
        Get the current position of the food.
        
        Returns:
            Position: The current food position.
        """
        return self._position
    
    def _generate_food(self) -> Position:
        """
        Generate a new random position for the food.
        
        Returns:
            Position: A randomly generated food position.
        """
        return Position(
            random.randint(0, self._grid_width - 1),
            random.randint(0, self._grid_height - 1)
        )
    
    def generate_food(self) -> Position:
        """
        Generate new food at a random position.
        
        Returns:
            Position: The new food position.
        """
        self._position = self._generate_food()
        return self._position
    
    def reset(self) -> None:
        """
        Reset the food to a new random position.
        """
        self._position = self._generate_food()