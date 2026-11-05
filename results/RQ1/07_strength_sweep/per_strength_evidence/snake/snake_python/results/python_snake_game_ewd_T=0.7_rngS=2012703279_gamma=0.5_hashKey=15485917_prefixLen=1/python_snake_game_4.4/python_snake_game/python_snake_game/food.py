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
    
    def __init__(self, screen_width: int, screen_height: int, grid_size: int) -> None:
        """
        Initialize the Food with screen dimensions and grid size.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
            grid_size: Size of the grid cells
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
        with the current snake position.
        """
        # Generate random position within screen bounds
        x = random.randint(0, (self._screen_width - self._grid_size) // self._grid_size)
        y = random.randint(0, (self._screen_height - self._grid_size) // self._grid_size)
        
        # Snap to grid
        self._position = (x * self._grid_size, y * self._grid_size)
    
    def generate_food(self, snake_body: list) -> None:
        """
        Generate new food position, ensuring it doesn't collide with snake.
        
        Args:
            snake_body: List of (x, y) tuples representing snake body positions
        """
        # Keep generating until we find a non-colliding position
        while True:
            self._generate_food()
            if self._position not in snake_body:
                break