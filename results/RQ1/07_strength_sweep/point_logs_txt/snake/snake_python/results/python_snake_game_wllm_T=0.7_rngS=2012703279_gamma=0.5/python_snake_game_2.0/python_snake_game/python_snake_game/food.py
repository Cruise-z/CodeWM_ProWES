"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game grid.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the game.
    
    Food appears at random positions on the game grid and can be eaten
    by the snake to grow and increase score.
    """
    
    def __init__(self, grid_size: Tuple[int, int], 
                 cell_size: int = 20):
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_size: Tuple (width, height) representing the game grid dimensions.
            cell_size: Size of each grid cell in pixels (default: 20).
        """
        self._grid_size = grid_size
        self._cell_size = cell_size
        self._position = (0, 0)
        self._is_eaten = True  # Initially marked as eaten to trigger generation
        
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food position in grid coordinates.
        """
        return self._position
    
    @property
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise.
        """
        return self._is_eaten
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position not occupied by the snake.
        
        Args:
            snake_segments: List of (x, y) tuples representing snake segments.
        """
        if not self._is_eaten:
            return
            
        # Create a set of all snake positions for quick lookup
        snake_positions = set(snake_segments)
        
        # Keep generating new positions until we find one not occupied by snake
        max_attempts = 100  # Prevent infinite loop
        attempts = 0
        
        while attempts < max_attempts:
            # Generate random position within grid bounds
            x = random.randint(0, self._grid_size[0] - 1)
            y = random.randint(0, self._grid_size[1] - 1)
            
            # Check if position is not occupied by snake
            if (x, y) not in snake_positions:
                self._position = (x, y)
                self._is_eaten = False
                return
                
            attempts += 1
            
        # If we couldn't find a valid position after max_attempts,
        # just place it at the first available spot (this shouldn't happen
        # in normal gameplay with reasonable grid sizes)
        self._position = (0, 0)
        self._is_eaten = False
    
    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This should be called when the snake eats the food.
        """
        self._is_eaten = True
    
    def get_pixel_position(self) -> Tuple[int, int]:
        """
        Get the pixel position of the food for rendering.
        
        Returns:
            Tuple (x, y) representing the food position in pixels.
        """
        return (
            self._position[0] * self._cell_size,
            self._position[1] * self._cell_size
        )
    
    def reset(self) -> None:
        """
        Reset the food state to be ready for a new game.
        """
        self._is_eaten = True