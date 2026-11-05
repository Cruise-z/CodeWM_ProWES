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
    
    def __init__(self, screen_width: int, screen_height: int,
                 cell_size: int = 20) -> None:
        """
        Initialize the Food with game dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            cell_size: Size of each grid cell in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = cell_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y) tuple
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate a new position for the food.
        
        The food position is randomly placed within the game area,
        aligned to the grid defined by cell_size.
        """
        # Calculate maximum grid positions
        max_x = self._screen_width // self._cell_size
        max_y = self._screen_height // self._cell_size
        
        # Generate random grid coordinates
        grid_x = random.randint(0, max_x - 1)
        grid_y = random.randint(0, max_y - 1)
        
        # Convert grid coordinates to pixel coordinates
        self._position = (grid_x * self._cell_size, grid_y * self._cell_size)
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method updates the food's position to a new random location
        within the game boundaries.
        """
        self._generate_food()