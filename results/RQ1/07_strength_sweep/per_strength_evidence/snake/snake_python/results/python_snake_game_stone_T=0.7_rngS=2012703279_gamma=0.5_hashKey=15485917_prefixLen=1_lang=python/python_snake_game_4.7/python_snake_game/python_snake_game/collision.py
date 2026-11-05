"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision_with_food(snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            
        Returns:
            True if collision occurs, False otherwise
        """
        return snake_head == food_position
    
    @staticmethod
    def check_collision_with_walls(snake_head: Tuple[int, int], grid_size: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            grid_size: Dimensions of the game grid (width, height)
            
        Returns:
            True if collision occurs with walls, False otherwise
        """
        head_x, head_y = snake_head
        grid_width, grid_height = grid_size
        
        return (
            head_x < 0 or 
            head_x >= grid_width or 
            head_y < 0 or 
            head_y >= grid_height
        )
    
    @staticmethod
    def check_collision_with_self(snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of all snake segments (x, y)
            
        Returns:
            True if collision occurs with self, False otherwise
        """
        if not snake_segments:
            return False
            
        head = snake_segments[0]
        # Check if head collides with any segment except the head itself
        for segment in snake_segments[1:]:
            if segment == head:
                return True
        return False