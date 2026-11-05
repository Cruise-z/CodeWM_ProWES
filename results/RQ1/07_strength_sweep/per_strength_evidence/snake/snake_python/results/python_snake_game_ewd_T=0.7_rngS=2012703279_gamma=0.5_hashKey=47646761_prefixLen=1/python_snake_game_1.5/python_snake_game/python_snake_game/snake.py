"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the game boundaries.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head (x, y).
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (10, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the current direction.
        The head moves, and the tail follows.
        """
        # Get the current head position
        head_x, head_y = self._segments[0]
        
        # Calculate new head position
        new_head_x = head_x + self._direction[0]
        new_head_y = head_y + self._direction[1]
        
        # Insert new head at the beginning of the segments list
        self._segments.insert(0, (new_head_x, new_head_y))
        
        # Remove the last segment (tail)
        self._segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the same position as the current tail,
        effectively increasing the snake's length.
        """
        # Get the current tail position
        tail_x, tail_y = self._segments[-1]
        
        # Add a new segment at the tail position
        self._segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: New direction as (dx, dy) tuple.
        """
        self._direction = new_direction
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head.
        """
        return self._segments[0]
        
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of (x, y) coordinates representing each segment.
        """
        return self._segments[:]
        
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise.
        """
        head = self._segments[0]
        # Check if head collides with any body segment (excluding the head itself)
        for segment in self._segments[1:]:
            if segment == head:
                return True
        return False