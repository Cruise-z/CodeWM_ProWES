"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic for the snake game, including wall collisions,
self-collisions, and food collisions.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Handles collision detection for the snake game."""
    
    @staticmethod
    def check_wall_collision(head_position: Tuple[int, int], 
                           grid_size: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the walls.
        
        Args:
            head_position: The current position of the snake's head (x, y)
            grid_size: The dimensions of the game grid (width, height)
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = head_position
        grid_width, grid_height = grid_size
        
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)
    
    @staticmethod
    def check_self_collision(snake_body: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_body: List of (x, y) tuples representing snake body positions
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        if len(snake_body) <= 1:
            return False
            
        head = snake_body[0]
        # Check if head collides with any body segment (excluding the head itself)
        return head in snake_body[1:]
    
    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            food_position: The current position of the food (x, y)
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return snake_head == food_position