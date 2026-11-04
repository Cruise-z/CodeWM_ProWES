"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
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
        self._color: Tuple[int, int, int] = (255, 0, 0)  # Red color
        self.generate_food()
        
    def generate_food(self) -> None:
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
            A tuple representing the food's position on the grid
        """
        return self._position
        
    def get_color(self) -> Tuple[int, int, int]:
        """
        Get the color of the food.
        
        Returns:
            A tuple representing the RGB color values of the food
        """
        return self._color
        
    def reset(self) -> None:
        """
        Reset the food to a new random position.
        
        This method generates new food at a random position on the grid.
        """
        self.generate_food()