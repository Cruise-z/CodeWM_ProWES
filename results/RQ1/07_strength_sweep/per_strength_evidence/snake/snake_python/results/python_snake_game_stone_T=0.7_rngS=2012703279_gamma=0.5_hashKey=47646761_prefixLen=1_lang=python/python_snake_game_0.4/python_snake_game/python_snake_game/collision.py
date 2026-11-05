"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check various types of collisions
    that occur during gameplay, such as snake-self collisions and
    food collection.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Collision detector with game grid parameters.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> dict:
        """
        Check for all types of collisions in the game.
        
        Args:
            snake_head: The current position of the snake's head
            snake_segments: List of all snake segment positions
            food_position: The current position of the food
            
        Returns:
            A dictionary containing collision status for different scenarios:
            - head_wall_collision: True if snake head hits boundary
            - head_self_collision: True if snake head collides with itself
            - food_collision: True if snake head collides with food
        """
        # Check wall collision
        head_x, head_y = snake_head
        wall_collision = (
            head_x < 0 or 
            head_x >= self.grid_width * self.segment_size or 
            head_y < 0 or 
            head_y >= self.grid_height * self.segment_size
        )
        
        # Check self collision (head hitting any part of the body)
        self_collision = snake_head in snake_segments[1:]
        
        # Check food collision
        food_collision = snake_head == food_position
        
        return {
            "head_wall_collision": wall_collision,
            "head_self_collision": self_collision,
            "food_collision": food_collision
        }
    
    def check_game_over(self, snake_head: Tuple[int, int], 
                       snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Determine if the game is over based on collision states.
        
        Args:
            snake_head: The current position of the snake's head
            snake_segments: List of all snake segment positions
            food_position: The current position of the food
            
        Returns:
            True if the game should end due to collision, False otherwise
        """
        collisions = self.check_collision(snake_head, snake_segments, food_position)
        return collisions["head_wall_collision"] or collisions["head_self_collision"]
    
    def check_food_eaten(self, snake_head: Tuple[int, int], 
                        food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food
            
        Returns:
            True if the snake head is at the same position as the food
        """
        return snake_head == food_position