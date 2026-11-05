"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 initial_direction: Tuple[int, int] = (1, 0),
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with its initial properties.
        
        Args:
            initial_position: The starting position of the snake's head
            initial_direction: The initial direction of movement (dx, dy)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self.direction = initial_direction
        self.segments = [initial_position]
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the current direction.
        The head moves while the tail follows.
        """
        # Calculate new head position
        head_x, head_y = self.segments[0]
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head position
        self.segments.insert(0, new_head)
        
        # Remove tail segment to maintain length (unless growing)
        self.segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the current tail position.
        """
        # Get the position of the last segment
        tail_x, tail_y = self.segments[-1]
        
        # Add new segment at the tail position
        self.segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction of movement.
        
        Args:
            new_direction: The new direction as (dx, dy) tuple
            
        Note: Prevents 180-degree turns (can't reverse into itself)
        """
        # Check if the new direction is opposite to current direction
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        return self.segments[0]
        
    def get_all_segments(self) -> List[Tuple[int, int]]:
        """
        Get all the segments of the snake.
        
        Returns:
            A list of (x, y) coordinates for each segment
        """
        return self.segments.copy()
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any part of its body,
            False otherwise
        """
        head = self.get_head_position()
        # Check if head collides with any segment except the head itself
        for i, segment in enumerate(self.segments):
            if i > 0 and segment == head:
                return True
        return False
        
    def check_collision_with_walls(self, screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake has collided with the walls of the game area.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            
        Returns:
            True if the snake's head has collided with any wall,
            False otherwise
        """
        head_x, head_y = self.get_head_position()
        
        # Check boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False