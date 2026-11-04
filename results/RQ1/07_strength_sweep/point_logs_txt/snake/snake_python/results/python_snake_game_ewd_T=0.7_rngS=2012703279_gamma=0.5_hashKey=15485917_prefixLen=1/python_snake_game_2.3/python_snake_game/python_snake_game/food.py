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
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            cell_size: The size of each grid cell in pixels (default: 20)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = cell_size
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True
        
    def generate_food(self, snake_body: list) -> None:
        """
        Generate a new food item at a random position not occupied by the snake.
        
        Args:
            snake_body: List of tuples representing the snake's body segments
        """
        # Keep generating new positions until we find one not occupied by the snake
        while True:
            # Generate random position within screen bounds
            x = random.randint(0, (self._screen_width // self._cell_size) - 1)
            y = random.randint(0, (self._screen_height // self._cell_size) - 1)
            
            # Convert to pixel coordinates
            self._position = (x * self._cell_size, y * self._cell_size)
            
            # Check if this position is already occupied by the snake
            if self._position not in snake_body:
                break
                
        self._is_eaten = False
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple (x, y) representing the food's position in pixels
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
            eaten: Boolean indicating whether the food is eaten
        """
        self._is_eaten = eaten