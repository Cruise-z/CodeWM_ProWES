"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Handles collision detection logic for the snake game."""
    
    @staticmethod
    def check_wall_collision(position: Tuple[int, int], screen_width: int, screen_height: int, 
                           segment_size: int = 20) -> bool:
        """
        Check if a position collides with the game screen boundaries.
        
        Args:
            position: The (x, y) position to check
            screen_width: Width of the game screen
            screen_height: Height of the game screen
            segment_size: Size of each snake segment (default: 20)
            
        Returns:
            True if collision with wall occurs, False otherwise
        """
        x, y = position
        
        # Check if position is outside screen boundaries
        if x < 0 or x >= screen_width or y < 0 or y >= screen_height:
            return True
            
        return False
    
    @staticmethod
    def check_snake_collision(snake_positions: List[Tuple[int, int]], 
                            food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_positions: List of (x, y) tuples representing snake segments
            food_position: (x, y) tuple representing food position
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        if not snake_positions:
            return False
            
        head_position = snake_positions[0]
        return head_position == food_position
    
    @staticmethod
    def check_self_collision(snake_positions: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake_positions: List of (x, y) tuples representing snake segments
            
        Returns:
            True if snake collides with itself, False otherwise
        """
        if len(snake_positions) < 2:
            return False
            
        head_position = snake_positions[0]
        # Check if head collides with any body segment (excluding the tail)
        body_segments = snake_positions[1:]
        return head_position in body_segments