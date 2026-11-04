"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking within the game world.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to user input.
    """
    
    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Snake instance.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
            segment_size: The width and height of each snake segment in pixels
        """
        self.segment_size = segment_size
        self.segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (1, 0)  # Start moving right
        self.grow_pending: int = 0
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and the tail
        is removed unless the snake is growing. If growing, the tail is
        not removed, effectively increasing the snake's length.
        """
        if not self.segments:
            return
            
        # Calculate new head position based on direction
        head_x, head_y = self.segments[0]
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Insert new head at the beginning
        self.segments.insert(0, new_head)
        
        # Remove tail if not growing
        if self.grow_pending > 0:
            self.grow_pending -= 1
        else:
            self.segments.pop()
            
    def grow(self) -> None:
        """
        Mark the snake to grow by one segment.
        
        The actual growth occurs during the next move operation.
        This allows the snake to grow gradually rather than immediately.
        """
        self.grow_pending += 1
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake's movement.
        
        Prevents 180-degree turns (e.g., from right to left).
        
        Args:
            new_direction: New direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        if not self.segments:
            return (0, 0)
        return self.segments[0]
        
    def get_body_positions(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake body segments except the head.
        
        Returns:
            List of (x, y) coordinates for each body segment
        """
        return self.segments[1:]
        
    def get_all_positions(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake segments (head and body).
        
        Returns:
            List of (x, y) coordinates for each segment
        """
        return self.segments.copy()
        
    def is_colliding_with_self(self) -> bool:
        """
        Check if the snake's head is colliding with any part of its body.
        
        Returns:
            True if head collides with body, False otherwise
        """
        if len(self.segments) < 2:
            return False
            
        head = self.get_head_position()
        body_segments = self.get_body_positions()
        
        return head in body_segments
        
    def reset(self, initial_position: Tuple[int, int]) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake's head
        """
        self.segments = [initial_position]
        self.direction = (1, 0)
        self.grow_pending = 0