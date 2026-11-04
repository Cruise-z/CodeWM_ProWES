"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """Handles collision detection in the game."""
    
    def __init__(self, grid_width: int, grid_height: int) -> None:
        """
        Initialize the Collision handler with grid dimensions.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int],
                       snake_body: list) -> dict:
        """
        Check for collisions between snake, food, and boundaries.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            snake_body: List of tuples representing snake body positions
            
        Returns:
            Dictionary containing collision status information:
            - head_wall_collision: True if snake head hits wall
            - head_self_collision: True if snake head hits itself
            - food_collision: True if snake head eats food
        """
        # Check wall collision
        head_x, head_y = snake_head
        head_wall_collision = (
            head_x < 0 or 
            head_x >= self._grid_width or 
            head_y < 0 or 
            head_y >= self._grid_height
        )
        
        # Check self collision
        head_self_collision = snake_head in snake_body[1:]
        
        # Check food collision
        food_collision = snake_head == food_position
        
        return {
            "head_wall_collision": head_wall_collision,
            "head_self_collision": head_self_collision,
            "food_collision": food_collision
        }