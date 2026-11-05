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
        
        The food will be placed at a position that does not overlap
        with any snake segments.
        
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
            
        # Keep generating until we find a non-overlapping position
        max_attempts = 100
        attempts = 0
        
        while attempts < max_attempts:
            width, height = game_area
            x = random.randint(0, (width // self._grid_size) - 1) * self._grid_size
            y = random.randint(0, (height // self._grid_size) - 1) * self._grid_size
            
            # Check if this position overlaps with any snake segment
            overlapping = False
            for segment in snake_segments:
                if segment == (x, y):
                    overlapping = True
                    break
                    
            if not overlapping:
                self._position = (x, y)
                self._is_eaten = False
                return
                
            attempts += 1
            
        # If we couldn't find a valid position after max_attempts,
        # just place it at a random position (may overlap with snake)
        x = random.randint(0, (width // self._grid_size) - 1) * self._grid_size
        y = random.randint(0, (height // self._grid_size) - 1) * self._grid_size
        self._position = (x, y)
        self._is_eaten = False

    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This method should be called when the snake eats the food.
        """
        self._is_eaten = True

    def reset(self) -> None:
        """
        Reset the food to an eaten state.
        
        This prepares the food to be regenerated in the next game cycle.
        """
        self._is_eaten = True