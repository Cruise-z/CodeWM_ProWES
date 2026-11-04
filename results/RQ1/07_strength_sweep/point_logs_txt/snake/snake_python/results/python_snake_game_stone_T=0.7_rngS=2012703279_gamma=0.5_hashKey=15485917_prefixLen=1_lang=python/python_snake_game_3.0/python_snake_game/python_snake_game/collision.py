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
    def check_collision(snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int],
                       screen_width: int,
                       screen_height: int,
                       snake_segments: List[Tuple[int, int]]) -> str:
        """
        Check for collisions in the game.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            snake_segments: List of all snake segment positions
            
        Returns:
            String indicating collision type: 'boundary', 'self', 'food', or 'none'
        """
        # Check boundary collision
        head_x, head_y = snake_head
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return 'boundary'
        
        # Check self collision (excluding the head)
        if snake_head in snake_segments[1:]:
            return 'self'
        
        # Check food collision
        if snake_head == food_position:
            return 'food'
        
        return 'none'
    
    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int],
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head collides with food.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            
        Returns:
            True if collision detected, False otherwise
        """
        return snake_head == food_position
    
    @staticmethod
    def check_boundary_collision(snake_head: Tuple[int, int],
                               screen_width: int,
                               screen_height: int) -> bool:
        """
        Check if the snake head collides with screen boundaries.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            
        Returns:
            True if collision detected, False otherwise
        """
        head_x, head_y = snake_head
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)
    
    @staticmethod
    def check_self_collision(snake_head: Tuple[int, int],
                           snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake head collides with its own body.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            snake_segments: List of all snake segment positions
            
        Returns:
            True if collision detected, False otherwise
        """
        return snake_head in snake_segments[1:]