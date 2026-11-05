"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which provides methods for
detecting various types of collisions in the game.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Provides collision detection functionality for the game."""
    
    @staticmethod
    def check_collision(snake_head: Tuple[int, int], 
                       snake_body: List[Tuple[int, int]], 
                       food_position: Tuple[int, int],
                       screen_size: Tuple[int, int]) -> dict:
        """
        Check for various collision types in the game.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            snake_body: List of all snake segment positions
            food_position: Position of the food (x, y)
            screen_size: Dimensions of the game screen (width, height)
            
        Returns:
            Dictionary containing collision status for different scenarios:
            - head_hit_body: bool, whether snake head hit its body
            - head_hit_wall: bool, whether snake head hit screen boundary
            - ate_food: bool, whether snake ate the food
        """
        # Initialize collision results
        collision_result = {
            'head_hit_body': False,
            'head_hit_wall': False,
            'ate_food': False
        }
        
        # Check if snake head hits its own body (excluding head itself)
        if len(snake_body) > 1:
            for segment in snake_body[1:]:  # Skip the head
                if segment == snake_head:
                    collision_result['head_hit_body'] = True
                    break
                    
        # Check if snake head hits screen boundaries
        screen_width, screen_height = screen_size
        head_x, head_y = snake_head
        
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            collision_result['head_hit_wall'] = True
            
        # Check if snake ate the food
        if snake_head == food_position:
            collision_result['ate_food'] = True
            
        return collision_result
        
    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Simple check to see if snake head collides with food.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            
        Returns:
            True if snake head is at the same position as food, False otherwise
        """
        return snake_head == food_position
        
    @staticmethod
    def check_body_collision(snake_head: Tuple[int, int], 
                           snake_body: List[Tuple[int, int]]) -> bool:
        """
        Check if snake head collides with its own body.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            snake_body: List of all snake segment positions
            
        Returns:
            True if snake head collides with body, False otherwise
        """
        # Skip checking the head itself
        for segment in snake_body[1:]:
            if segment == snake_head:
                return True
        return False
        
    @staticmethod
    def check_wall_collision(snake_head: Tuple[int, int], 
                           screen_size: Tuple[int, int]) -> bool:
        """
        Check if snake head collides with screen boundaries.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            screen_size: Dimensions of the game screen (width, height)
            
        Returns:
            True if snake head hits wall, False otherwise
        """
        screen_width, screen_height = screen_size
        head_x, head_y = snake_head
        
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)