"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or boundaries.
    """
    
    def __init__(self, initial_position: Tuple[int, int], initial_direction: str = "RIGHT") -> None:
        """
        Initialize the Snake with an initial position and direction.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            initial_direction: The initial direction of movement ('UP', 'DOWN', 'LEFT', 'RIGHT')
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: str = initial_direction
        self._growing: bool = False
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The coordinates of the snake's head (x, y)
        """
        return self._segments[0]
    
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of coordinate tuples representing each segment
        """
        return self._segments.copy()
    
    @property
    def direction(self) -> str:
        """
        Get the current direction of the snake.
        
        Returns:
            The direction string ('UP', 'DOWN', 'LEFT', 'RIGHT')
        """
        return self._direction
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the direction.
        The head moves, and other segments follow the previous segment's position.
        """
        # Get current head position
        head_x, head_y = self.head
        
        # Calculate new head position based on direction
        if self._direction == "UP":
            new_head = (head_x, head_y - 1)
        elif self._direction == "DOWN":
            new_head = (head_x, head_y + 1)
        elif self._direction == "LEFT":
            new_head = (head_x - 1, head_y)
        elif self._direction == "RIGHT":
            new_head = (head_x + 1, head_y)
        else:
            # Invalid direction, keep current position
            new_head = (head_x, head_y)
        
        # Insert new head position at the beginning
        self._segments.insert(0, new_head)
        
        # If not growing, remove the tail (last segment)
        if not self._growing:
            self._segments.pop()
        else:
            # Reset growing flag after growth
            self._growing = False
    
    def change_direction(self, new_direction: str) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction to set ('UP', 'DOWN', 'LEFT', 'RIGHT')
        """
        # Prevent 180-degree turns (can't reverse direction)
        if (new_direction == "UP" and self._direction != "DOWN") or \
           (new_direction == "DOWN" and self._direction != "UP") or \
           (new_direction == "LEFT" and self._direction != "RIGHT") or \
           (new_direction == "RIGHT" and self._direction != "LEFT"):
            self._direction = new_direction
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method marks the snake to grow during the next move operation.
        """
        self._growing = True
    
    def is_colliding_with_self(self) -> bool:
        """
        Check if the snake's head is colliding with any of its own segments.
        
        Returns:
            True if collision detected, False otherwise
        """
        head = self.head
        # Check if head position matches any segment position except the head itself
        for i, segment in enumerate(self._segments):
            if i > 0 and segment == head:
                return True
        return False