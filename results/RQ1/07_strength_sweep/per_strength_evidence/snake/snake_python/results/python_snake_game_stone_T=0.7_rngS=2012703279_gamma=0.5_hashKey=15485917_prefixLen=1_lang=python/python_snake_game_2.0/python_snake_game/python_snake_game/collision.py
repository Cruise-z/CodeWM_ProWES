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
    def check_wall_collision(head_position: Tuple[int, int], 
                           screen_width: int, 
                           screen_height: int, 
                           cell_size: int = 20) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            head_position: Current position of the snake's head (x, y)
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            cell_size: Size of each grid cell in pixels
            
        Returns:
            True if collision with wall occurs, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False
    
    @staticmethod
    def check_self_collision(snake_head: Tuple[int, int], 
                           snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            snake_segments: List of all snake segment positions
            
        Returns:
            True if collision with self occurs, False otherwise
        """
        # Skip the head segment since it would always collide with itself
        for segment in snake_segments[1:]:
            if segment == snake_head:
                return True
        return False
    
    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], 
                          food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            
        Returns:
            True if collision with food occurs, False otherwise
        """
        return snake_head == food_position