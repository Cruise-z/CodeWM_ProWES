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
            The (x, y) position of the food
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The position is chosen such that it aligns with the grid system
        and doesn't overlap with the snake's current position.
        """
        # Calculate maximum grid positions
        max_x = self._screen_width // self._cell_size - 1
        max_y = self._screen_height // self._cell_size - 1
        
        # Generate random position within grid
        self._position = (
            random.randint(0, max_x),
            random.randint(0, max_y)
        )
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position, avoiding snake segments.
        
        Args:
            snake_segments: List of (x, y) tuples representing snake segments
        """
        # Keep generating until we find a position not occupied by snake
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break