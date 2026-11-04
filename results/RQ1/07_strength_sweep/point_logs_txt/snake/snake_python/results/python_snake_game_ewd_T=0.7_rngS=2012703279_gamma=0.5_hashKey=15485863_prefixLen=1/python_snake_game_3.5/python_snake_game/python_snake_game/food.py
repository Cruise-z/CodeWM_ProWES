"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles food generation
and positioning within the game.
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
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self._generated = False
        
    def generate_food(self, snake_body: list) -> None:
        """
        Generate new food at a random position that doesn't overlap with snake.
        
        Args:
            snake_body: List of tuples representing snake body positions
        """
        # Keep generating until we find a position not occupied by snake
        while True:
            # Generate random position within grid bounds
            x = random.randint(0, self._grid_width - 1)
            y = random.randint(0, self._grid_height - 1)
            
            # Check if position overlaps with snake body
            if (x, y) not in snake_body:
                self._position = (x, y)
                self._generated = True
                break
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Return the current position of the food.
        
        Returns:
            Tuple representing (x, y) position of food
        """
        return self._position
    
    @property
    def generated(self) -> bool:
        """
        Check if food has been generated.
        
        Returns:
            True if food has been generated, False otherwise
        """
        return self._generated