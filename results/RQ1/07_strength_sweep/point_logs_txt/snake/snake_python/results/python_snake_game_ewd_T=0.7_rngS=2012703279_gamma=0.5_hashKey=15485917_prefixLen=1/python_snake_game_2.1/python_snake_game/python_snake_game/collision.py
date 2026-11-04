"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Handles collision detection for the snake game."""
    
    @staticmethod
    def check_collision(snake_body: List[Tuple[int, int]], 
                       food_position: Tuple[int, int],
                       screen_width: int,
                       screen_height: int,
                       grid_size: int = 20) -> str:
        """
        Check for collisions in the game.
        
        Args:
            snake_body: List of (x, y) tuples representing snake body segments
            food_position: Tuple (x, y) representing food position
            screen_width: Width of the game screen
            screen_height: Height of the game screen
            grid_size: Size of grid cells (default: 20)
            
        Returns:
            String indicating collision type: "wall", "self", "food", or "none"
        """
        if not snake_body:
            return "none"
            
        # Get snake head position
        head_x, head_y = snake_body[0]
        
        # Check wall collision
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return "wall"
        
        # Check self collision (skip head when checking body)
        for segment in snake_body[1:]:
            if head_x == segment[0] and head_y == segment[1]:
                return "self"
        
        # Check food collision
        if head_x == food_position[0] and head_y == food_position[1]:
            return "food"
        
        return "none"
    
    @staticmethod
    def check_food_collision(snake_body: List[Tuple[int, int]], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if snake head collides with food.
        
        Args:
            snake_body: List of (x, y) tuples representing snake body segments
            food_position: Tuple (x, y) representing food position
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        if not snake_body:
            return False
            
        head_x, head_y = snake_body[0]
        food_x, food_y = food_position
        
        return head_x == food_x and head_y == food_y