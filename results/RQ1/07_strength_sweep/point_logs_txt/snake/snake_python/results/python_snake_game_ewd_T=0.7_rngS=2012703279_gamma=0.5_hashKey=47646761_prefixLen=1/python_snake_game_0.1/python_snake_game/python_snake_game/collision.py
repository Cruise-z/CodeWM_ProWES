"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions
    and snake-boundary collisions.
    """
    
    def __init__(self, screen_width: int, screen_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision detector with game dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            snake_head: Position of the snake head as (x, y) tuple
            food_position: Position of the food as (x, y) tuple
            
        Returns:
            True if collision occurs, False otherwise
        """
        # Simple bounding box collision detection
        head_x, head_y = snake_head
        food_x, food_y = food_position
        
        # Check if the snake head overlaps with the food
        return (head_x == food_x and head_y == food_y)
    
    def check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the game boundary.
        
        Args:
            snake_head: Position of the snake head as (x, y) tuple
            
        Returns:
            True if collision with boundary occurs, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        return (head_x < 0 or head_x >= self.screen_width or 
                head_y < 0 or head_y >= self.screen_height)
    
    def check_self_collision(self, snake_head: Tuple[int, int], 
                            body_positions: list) -> bool:
        """
        Check if the snake head has collided with its own body.
        
        Args:
            snake_head: Position of the snake head as (x, y) tuple
            body_positions: List of body segment positions
            
        Returns:
            True if collision with self occurs, False otherwise
        """
        return snake_head in body_positions