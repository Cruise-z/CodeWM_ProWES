"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking for the snake game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, screen_width: int, screen_height: int, 
                 cell_size: int = 20) -> None:
        """
        Initialize the Food with screen dimensions and cell size.
        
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
        Generate a new food position at a random location on the grid.
        
        The food position is chosen such that it aligns with the grid
        and doesn't overlap with the snake's current position.
        """
        # Calculate maximum grid positions
        max_x = self._screen_width // self._cell_size
        max_y = self._screen_height // self._cell_size
        
        # Generate random position within grid
        x = random.randint(0, max_x - 1)
        y = random.randint(0, max_y - 1)
        
        # Convert grid coordinates to pixel coordinates
        self._position = (x * self._cell_size, y * self._cell_size)
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food position, avoiding snake segments.
        
        Args:
            snake_segments: List of current snake segment positions
        """
        # Keep generating until we find a position not occupied by snake
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break