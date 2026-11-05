"""
Collision detection module for the Python Snake Game.

This module implements the Collision class which handles collision
detection between the snake and food, as well as snake self-collision.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check if the snake has collided
    with food or with itself.
    """

    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int], 
                           grid_size: int) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            snake_head: The position of the snake's head
            food_position: The position of the food
            grid_size: The size of each grid cell in pixels
            
        Returns:
            True if the snake head is colliding with the food, False otherwise
        """
        return snake_head == food_position
    
    @staticmethod
    def check_self_collision(snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: A list of positions representing each segment of the snake
            
        Returns:
            True if the snake's head has collided with any part of its body, False otherwise
        """
        if len(snake_segments) <= 1:
            return False
            
        head = snake_segments[0]
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake_segments[1:]:
            if head == segment:
                return True
                
        return False
    
    @staticmethod
    def check_wall_collision(snake_head: Tuple[int, int], 
                           screen_width: int, 
                           screen_height: int, 
                           grid_size: int) -> bool:
        """
        Check if the snake head has collided with the screen walls.
        
        Args:
            snake_head: The position of the snake's head
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            grid_size: The size of each grid cell in pixels
            
        Returns:
            True if the snake head is outside the screen boundaries, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)