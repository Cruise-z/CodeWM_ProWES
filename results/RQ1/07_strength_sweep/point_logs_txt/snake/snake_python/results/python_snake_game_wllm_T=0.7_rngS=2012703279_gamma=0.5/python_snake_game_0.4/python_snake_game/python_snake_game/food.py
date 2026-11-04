"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles the generation
and positioning of food items in the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents a food item in the game.
    
    Food items are generated at random positions and can be consumed
    by the snake to grow longer.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the food with a grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._generated = False
        
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y)
        """
        return self._position
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate a new food item at a random position not occupied by the snake.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Create a set of snake positions for faster lookup
        snake_positions = set(snake_segments)
        
        # Keep generating until we find a position not occupied by the snake
        while True:
            # Generate random position within grid bounds
            x = random.randint(0, self._grid_size[0] - 1)
            y = random.randint(0, self._grid_size[1] - 1)
            
            # Check if this position is already occupied by the snake
            if (x, y) not in snake_positions:
                self._position = (x, y)
                self._generated = True
                break