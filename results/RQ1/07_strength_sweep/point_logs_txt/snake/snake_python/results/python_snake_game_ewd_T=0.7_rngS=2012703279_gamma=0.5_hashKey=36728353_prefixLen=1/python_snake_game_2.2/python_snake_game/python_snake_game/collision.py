"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Handles collision detection logic for the snake game."""
    
    @staticmethod
    def check_collision(snake_body: List[Tuple[int, int]], 
                       food_position: Tuple[int, int],
                       grid_size: Tuple[int, int]) -> dict:
        """
        Check for collisions between snake and food, and snake and itself.
        
        Args:
            snake_body: List of tuples representing snake body segments
            food_position: Tuple representing food position
            grid_size: Tuple representing grid dimensions (width, height)
            
        Returns:
            Dictionary containing collision status and type:
            {
                'snake_food_collision': bool,
                'snake_self_collision': bool,
                'out_of_bounds_collision': bool
            }
        """
        if not snake_body:
            return {
                'snake_food_collision': False,
                'snake_self_collision': False,
                'out_of_bounds_collision': False
            }
            
        head = snake_body[0]
        head_x, head_y = head
        grid_width, grid_height = grid_size
        
        # Check if snake head collides with food
        snake_food_collision = head == food_position
        
        # Check if snake head collides with itself
        snake_self_collision = head in snake_body[1:]
        
        # Check if snake head goes out of bounds
        out_of_bounds_collision = (
            head_x < 0 or 
            head_x >= grid_width or 
            head_y < 0 or 
            head_y >= grid_height
        )
        
        return {
            'snake_food_collision': snake_food_collision,
            'snake_self_collision': snake_self_collision,
            'out_of_bounds_collision': out_of_bounds_collision
        }
    
    @staticmethod
    def check_food_collision(snake_body: List[Tuple[int, int]], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_body: List of tuples representing snake body segments
            food_position: Tuple representing food position
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        if not snake_body:
            return False
            
        return snake_body[0] == food_position
    
    @staticmethod
    def check_self_collision(snake_body: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with its own body.
        
        Args:
            snake_body: List of tuples representing snake body segments
            
        Returns:
            True if snake head collides with body, False otherwise
        """
        if not snake_body or len(snake_body) < 2:
            return False
            
        head = snake_body[0]
        return head in snake_body[1:]
    
    @staticmethod
    def check_bounds_collision(head_position: Tuple[int, int], 
                              grid_size: Tuple[int, int]) -> bool:
        """
        Check if the given position is out of grid bounds.
        
        Args:
            head_position: Tuple representing position to check
            grid_size: Tuple representing grid dimensions (width, height)
            
        Returns:
            True if position is out of bounds, False otherwise
        """
        head_x, head_y = head_position
        grid_width, grid_height = grid_size
        
        return (
            head_x < 0 or 
            head_x >= grid_width or 
            head_y < 0 or 
            head_y >= grid_height
        )