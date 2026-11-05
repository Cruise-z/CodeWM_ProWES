"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision(snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int],
                       screen_width: int,
                       screen_height: int,
                       cell_size: int,
                       snake_segments: List[Tuple[int, int]]) -> str:
        """
        Check for collisions in the game.
        
        Args:
            snake_head: Current head position of the snake
            food_position: Current position of the food
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            cell_size: Size of each grid cell in pixels
            snake_segments: List of all snake segment positions
            
        Returns:
            String indicating the type of collision:
            - "wall" if snake hits the boundary
            - "self" if snake collides with itself
            - "food" if snake eats food
            - "none" if no collision occurs
        """
        # Check wall collision
        head_x, head_y = snake_head
        if (head_x < 0 or head_x >= screen_width // cell_size or
            head_y < 0 or head_y >= screen_height // cell_size):
            return "wall"
        
        # Check self collision (excluding the head)
        if snake_head in snake_segments[1:]:
            return "self"
        
        # Check food collision
        if snake_head == food_position:
            return "food"
        
        # No collision
        return "none"