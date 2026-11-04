"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles various collision
scenarios including snake-wall collisions and snake-food collisions.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection logic for the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay such as wall collisions, food collisions,
    and self-collision.
    """
    
    def __init__(self, screen_width: int, screen_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize collision detector with game boundaries.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with any wall.
        
        Args:
            head_position: Current position of the snake's head
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or
            head_y < 0 or head_y >= self.screen_height):
            return True
            
        return False
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with food.
        
        Args:
            snake_head: Position of the snake's head
            food_position: Position of the food item
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return snake_head == food_position
    
    def check_self_collision(self, snake_head: Tuple[int, int], 
                           body_positions: list) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            snake_head: Position of the snake's head
            body_positions: List of positions of body segments
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        return snake_head in body_positions