"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake consists of a list of segments where each segment
    represents a position on the game grid.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake (x, y)
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and
        the tail segment is removed to simulate movement.
        """
        if not self._segments:
            return
            
        # Get the current head position
        head_x, head_y = self._segments[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self._direction[0]
        new_head_y = head_y + self._direction[1]
        
        # Insert new head at the beginning of the segments list
        self._segments.insert(0, (new_head_x, new_head_y))
        
        # Remove the tail segment (last element)
        self._segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        if not self._segments:
            return
            
        # Get the current tail position
        tail_x, tail_y = self._segments[-1]
        
        # Add a new segment at the tail position
        self._segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction of movement.
        
        Args:
            new_direction: New direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns (can't move opposite to current direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        if not self._segments:
            return (0, 0)
        return self._segments[0]
        
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of (x, y) coordinates representing each segment
        """
        return self._segments.copy()
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        if len(self._segments) < 2:
            return False
            
        # Get the head position
        head = self._segments[0]
        
        # Check if head collides with any other segment
        for i, segment in enumerate(self._segments):
            if i == 0:
                continue  # Skip the head itself
            if segment == head:
                return True
                
        return False