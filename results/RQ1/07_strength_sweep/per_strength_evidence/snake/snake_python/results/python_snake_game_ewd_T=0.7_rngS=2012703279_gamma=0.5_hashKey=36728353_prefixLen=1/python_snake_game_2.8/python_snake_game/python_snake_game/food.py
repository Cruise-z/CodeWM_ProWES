"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food entity in the game."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the food with a given grid size.
        
        Args:
            grid_size: The grid dimensions (width, height) for food positioning
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The food position is chosen randomly within the grid boundaries
        and will not overlap with the snake's current body.
        """
        # Generate random position within grid
        self._position = (
            random.randint(0, self._grid_size[0] - 1),
            random.randint(0, self._grid_size[1] - 1)
        )
        
    def generate_food(self, snake_body: list) -> None:
        """
        Generate new food at a random position, avoiding snake body.
        
        Args:
            snake_body: List of (x, y) tuples representing snake segments
        """
        # Keep generating until we find a position not occupied by snake
        while True:
            self._generate_food()
            if self._position not in snake_body:
                break
                
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y) tuple
        """
        return self._position
        
    def reset(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Reset the food to its initial state with new grid size.
        
        Args:
            grid_size: The new grid dimensions (width, height) for food positioning
        """
        self._grid_size = grid_size
        self._generate_food()