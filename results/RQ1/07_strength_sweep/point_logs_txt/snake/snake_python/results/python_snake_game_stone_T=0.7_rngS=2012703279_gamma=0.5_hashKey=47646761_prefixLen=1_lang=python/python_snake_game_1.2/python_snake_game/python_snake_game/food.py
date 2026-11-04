"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake game.
    
    The food appears at random positions on the game board and can be eaten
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
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x, y coordinates of the food
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The position is chosen randomly within the grid boundaries.
        """
        max_x = self._grid_size[0] - 1
        max_y = self._grid_size[1] - 1
        
        self._position = (
            random.randint(0, max_x),
            random.randint(0, max_y)
        )
    
    def respawn(self, snake_segments: list) -> None:
        """
        Respawn the food at a new position, avoiding snake segments.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating new positions until we find one not occupied by the snake
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break
    
    def reset(self) -> None:
        """
        Reset the food to a random position.
        """
        self._generate_food()