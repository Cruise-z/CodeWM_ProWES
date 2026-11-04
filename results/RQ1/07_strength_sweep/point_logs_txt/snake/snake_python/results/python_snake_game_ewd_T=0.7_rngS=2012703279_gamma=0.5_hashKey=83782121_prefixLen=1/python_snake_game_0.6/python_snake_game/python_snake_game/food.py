"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items that the snake can eat.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents a food item in the game.
    
    Food items are generated at random positions within the game area
    and are consumed by the snake when it collides with them.
    """

    def __init__(self, grid_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_size: The size of each grid cell in pixels
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten: bool = True

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y) tuple
        """
        return self._position

    @property
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten

    def generate_food(self, game_area: Tuple[int, int], 
                     snake_segments: list) -> None:
        """
        Generate a new food item at a random position.
        
        The food will not be placed on top of the snake's current segments.
        
        Args:
            game_area: Dimensions of the game area as (width, height)
            snake_segments: List of current snake segment positions
        """
        if not snake_segments:
            # If no snake segments, place food anywhere
            width, height = game_area
            x = random.randint(0, (width // self._grid_size) - 1) * self._grid_size
            y = random.randint(0, (height // self._grid_size) - 1) * self._grid_size
            self._position = (x, y)
            self._is_eaten = False
            return
            
        # Keep generating until we find a valid position
        width, height = game_area
        max_x = width // self._grid_size - 1
        max_y = height // self._grid_size - 1
        
        while True:
            x = random.randint(0, max_x) * self._grid_size
            y = random.randint(0, max_y) * self._grid_size
            new_position = (x, y)
            
            # Check if this position overlaps with any snake segment
            if new_position not in snake_segments:
                self._position = new_position
                self._is_eaten = False
                break

    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This method should be called when the snake eats the food.
        """
        self._is_eaten = True