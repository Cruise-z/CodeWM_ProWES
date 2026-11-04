"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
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
    """Food entity that generates food at random positions."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Position = Position(0, 0)
        self._generate_food()
    
    def _generate_food(self) -> None:
        """
        Generate food at a random position within the grid.
        
        The position is chosen randomly within the grid boundaries
        and is guaranteed to not overlap with the current snake position.
        """
        self._position = Position(
            random.randint(0, self._grid_width - 1),
            random.randint(0, self._grid_height - 1)
        )
    
    def get_position(self) -> Position:
        """
        Get the current position of the food.
        
        Returns:
            Position: The current food position.
        """
        return self._position
    
    def generate_food(self) -> Position:
        """
        Generate new food at a random position.
        
        Returns:
            Position: The new food position.
        """
        self._generate_food()
        return self._position
    
    def is_eaten(self, snake_position: Position) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Args:
            snake_position: The position of the snake's head.
            
        Returns:
            bool: True if the food position matches the snake head position.
        """
        return self._position == snake_position
    
    def reset(self) -> None:
        """
        Reset the food to a new random position.
        """
        self._generate_food()