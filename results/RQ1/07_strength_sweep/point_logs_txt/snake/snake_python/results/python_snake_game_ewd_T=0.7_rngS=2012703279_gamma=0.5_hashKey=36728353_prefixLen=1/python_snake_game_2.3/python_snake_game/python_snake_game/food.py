"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake to consume.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food in the game that the snake can eat."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the food with a grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The food position is chosen randomly within the grid boundaries
        and will not overlap with the snake's current body positions.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self._grid_size
        self._position = (
            random.randint(0, grid_width - 1),
            random.randint(0, grid_height - 1)
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food's position
        """
        return self._position
        
    def generate_food(self, snake_body: list) -> None:
        """
        Generate new food at a random position, avoiding snake body.
        
        Args:
            snake_body: List of (x, y) tuples representing snake body positions
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            if self._position not in snake_body:
                break
                
    def reset(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Reset the food to initial state with new grid size.
        
        Args:
            grid_size: The new dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
        self._generate_food()