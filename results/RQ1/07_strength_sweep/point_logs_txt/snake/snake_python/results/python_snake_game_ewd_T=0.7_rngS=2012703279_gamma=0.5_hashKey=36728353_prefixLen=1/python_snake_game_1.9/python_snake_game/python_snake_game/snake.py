"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of a list of segments, each with a position.
    It can move in four directions (up, down, left, right) and grows
    when it eats food.
    """
    
    def __init__(self, initial_position: Tuple[int, int], 
                 segment_size: int = 20) -> None:
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the previous segment's
        position, with the head moving according to the current direction.
        """
        if not self._segments:
            return
            
        # Get the current head position
        head_x, head_y = self._segments[0]
        
        # Calculate new head position
        new_head_x = head_x + self._direction[0] * self._segment_size
        new_head_y = head_y + self._direction[1] * self._segment_size
        
        # Add new head position to beginning of segments list
        self._segments = [(new_head_x, new_head_y)] + self._segments[:-1]
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the position of the current tail segment.
        """
        if not self._segments:
            return
            
        # Get the position of the last segment (tail)
        tail_x, tail_y = self._segments[-1]
        
        # Add new segment at the tail position
        self._segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: A tuple representing the new direction (dx, dy)
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            A tuple containing the x and y coordinates of the head
        """
        if not self._segments:
            return (0, 0)
        return self._segments[0]
        
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segment positions of the snake.
        
        Returns:
            A list of tuples containing the x and y coordinates of each segment
        """
        return self._segments.copy()
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        if len(self._segments) < 2:
            return False
            
        head = self._segments[0]
        # Check if head collides with any body segment (excluding the head itself)
        for segment in self._segments[1:]:
            if head == segment:
                return True
        return False
        
    def reset(self, initial_position: Tuple[int, int]) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The new starting position for the snake
        """
        self._segments = [initial_position]
        self._direction = (1, 0)