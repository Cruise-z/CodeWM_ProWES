"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Python Snake Game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the food with a given grid size.
        
        Args:
            grid_size: A tuple (width, height) representing the game grid dimensions
        """
        self._grid_size = grid_size
        self._position = (0, 0)
        self._segment_size = 20
        self.generate_food()
        
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple (x, y) representing the food's position
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The position is chosen such that it doesn't overlap with the snake.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self._grid_size
        max_x = grid_width - 1
        max_y = grid_height - 1
        
        # Generate random position
        random_x = random.randint(0, max_x)
        random_y = random.randint(0, max_y)
        
        # Convert grid position to pixel position
        self._position = (
            random_x * self._segment_size,
            random_y * self._segment_size
        )
        
    def check_eaten(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake_head: A tuple (x, y) representing the snake's head position
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == self._position