"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, grid_width: int, grid_height: int) -> None:
        """
        Initialize the Food with grid dimensions.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
        """
        self._grid_width: int = grid_width
        self._grid_height: int = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    def _generate_food(self) -> None:
        """
        Generate a new position for the food item.
        
        The food position is randomly placed within the grid boundaries.
        """
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple representing the (x, y) coordinates of the food
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method places the food at a new random location on the grid.
        """
        self._generate_food()