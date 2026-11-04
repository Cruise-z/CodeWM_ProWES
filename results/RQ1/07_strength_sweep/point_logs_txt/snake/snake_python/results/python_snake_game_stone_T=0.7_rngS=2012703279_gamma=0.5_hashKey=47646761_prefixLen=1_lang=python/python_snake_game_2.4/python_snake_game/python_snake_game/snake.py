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
    It grows when it eats food and can collide with itself or the boundaries.
    """
    
    def __init__(self, initial_position: Tuple[int, int], initial_length: int = 3):
        """
        Initialize the snake with a given starting position and length.
        
        Args:
            initial_position: The (x, y) coordinates of the snake's head
            initial_length: The initial length of the snake (default: 3)
        """
        self._segments: List[Tuple[int, int]] = []
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
        # Initialize snake segments starting from the head position
        for i in range(initial_length):
            self._segments.append((
                initial_position[0] - i * self._direction[0],
                initial_position[1] - i * self._direction[1]
            ))
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other
        segments follow the previous segment's position.
        """
        # Calculate new head position based on current direction
        head_x, head_y = self._segments[0]
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Insert new head at the beginning of the segments list
        self._segments.insert(0, new_head)
        
        # Remove the tail segment (last segment) to maintain constant length
        self._segments.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        # Get the position of the tail segment
        tail = self._segments[-1]
        
        # Add a new segment at the tail position
        self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: A tuple representing the new direction (dx, dy)
        """
        # Prevent 180-degree turns (can't go opposite to current direction)
        if (
            new_direction[0] != -self._direction[0] or
            new_direction[1] != -self._direction[1]
        ):
            self._direction = new_direction
    
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get the current positions of all snake segments.
        
        Returns:
            A list of (x, y) tuples representing each segment's position
        """
        return self._segments.copy()
    
    def get_head(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            A tuple (x, y) representing the head's position
        """
        return self._segments[0]
    
    def get_length(self) -> int:
        """
        Get the current length of the snake.
        
        Returns:
            The number of segments in the snake
        """
        return len(self._segments)
    
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head collides with any of its body segments,
            False otherwise
        """
        head = self.get_head()
        
        # Check if head collides with any body segment (excluding the head itself)
        for segment in self._segments[1:]:
            if segment == head:
                return True
                
        return False