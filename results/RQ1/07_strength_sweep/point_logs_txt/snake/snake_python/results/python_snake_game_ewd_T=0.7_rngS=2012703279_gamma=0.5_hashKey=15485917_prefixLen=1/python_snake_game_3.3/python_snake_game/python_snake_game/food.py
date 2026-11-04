"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, screen_width: int, screen_height: int, grid_size: int = 20) -> None:
        """
        Initialize the Food with screen dimensions and grid size.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            grid_size: The size of the grid cells (default: 20)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) position of the food
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate a new food position randomly on the screen.
        
        The food position is snapped to the grid and must not overlap
        with the snake's body. This is a simplified implementation
        that doesn't check for snake collision.
        """
        # Calculate maximum grid positions
        max_x = self._screen_width // self._grid_size
        max_y = self._screen_height // self._grid_size
        
        # Generate random position within grid
        x = random.randint(0, max_x - 1)
        y = random.randint(0, max_y - 1)
        
        # Snap to grid
        self._position = (x * self._grid_size, y * self._grid_size)
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method updates the food's position to a new random location
        on the screen, ensuring it's aligned to the grid.
        """
        self._generate_food()