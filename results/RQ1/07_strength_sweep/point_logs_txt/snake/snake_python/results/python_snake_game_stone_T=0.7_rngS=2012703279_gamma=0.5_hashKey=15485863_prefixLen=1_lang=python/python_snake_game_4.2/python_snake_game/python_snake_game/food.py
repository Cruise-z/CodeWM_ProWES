"""
Food generation module for the Snake Game.

This module defines the Food class which handles the generation and
position tracking of food items in the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents a food item in the Snake Game.
    
    The food item appears at random positions on the game grid and can be
    eaten by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int, grid_height: int) -> None:
        """
        Initialize the Food with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self._generated = False
        
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food item
        """
        return self._position
    
    def generate_food(self, occupied_positions: list) -> None:
        """
        Generate a new food item at a random position that doesn't overlap
        with occupied positions (like the snake's body).
        
        Args:
            occupied_positions: A list of (x, y) tuples representing
                               occupied positions on the grid
        """
        # Keep generating until we find an unoccupied position
        while True:
            # Generate random position within grid bounds
            x = random.randint(0, self._grid_width - 1)
            y = random.randint(0, self._grid_height - 1)
            
            # Check if position is already occupied
            if (x, y) not in occupied_positions:
                self._position = (x, y)
                self._generated = True
                break
    
    def is_generated(self) -> bool:
        """
        Check if food has been generated.
        
        Returns:
            True if food has been generated, False otherwise
        """
        return self._generated