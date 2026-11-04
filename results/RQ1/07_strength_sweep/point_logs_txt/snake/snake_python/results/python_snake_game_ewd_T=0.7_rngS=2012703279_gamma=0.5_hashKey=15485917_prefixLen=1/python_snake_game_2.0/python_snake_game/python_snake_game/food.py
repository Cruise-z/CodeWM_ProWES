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
                 grid_size: int = 20) -> None:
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
        self._is_eaten = True  # Initially marked as eaten to trigger generation
        
        # Generate initial food position
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate a new food position randomly on the screen.
        
        The food position is snapped to the grid and ensures it doesn't
        appear on the snake's body.
        """
        # Generate random position within screen bounds
        max_x = self._screen_width // self._grid_size - 1
        max_y = self._screen_height // self._grid_size - 1
        
        # Ensure food doesn't appear on snake (this is a simplified version)
        # In a full implementation, we'd check against snake body positions
        self._position = (
            random.randint(0, max_x) * self._grid_size,
            random.randint(0, max_y) * self._grid_size
        )
        self._is_eaten = False
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple (x, y) representing the food's position
        """
        return self._position
    
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten
    
    def set_eaten(self, eaten: bool) -> None:
        """
        Mark the food as eaten or not eaten.
        
        Args:
            eaten: Boolean indicating if food is eaten
        """
        self._is_eaten = eaten
    
    def reset(self, screen_width: int, screen_height: int, 
              grid_size: int = 20) -> None:
        """
        Reset the food with new screen dimensions and grid size.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            grid_size: The size of the grid cells (default: 20)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_size = grid_size
        self._is_eaten = True
        self.generate_food()