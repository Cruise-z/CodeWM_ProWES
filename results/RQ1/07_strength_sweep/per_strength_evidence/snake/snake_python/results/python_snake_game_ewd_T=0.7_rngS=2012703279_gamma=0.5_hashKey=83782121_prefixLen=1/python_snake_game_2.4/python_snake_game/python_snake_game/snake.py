"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position management within the game.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to user input.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting coordinates of the snake's head
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (10, 0)  # Moving right by default
        
    def get_head(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The x,y coordinates of the snake's head
        """
        return self._segments[0]
    
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of tuples representing each segment's position
        """
        return self._segments.copy()
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction,
        and the tail segment is removed to simulate movement.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self._segments[0]
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head and remove tail
        self._segments.insert(0, new_head)
        self._segments.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it eats food, extending its body.
        """
        if not self._segments:
            return
            
        # Get the position of the last segment
        tail_x, tail_y = self._segments[-1]
        
        # Add new segment at the tail position
        self._segments.append((tail_x, tail_y))
    
    def change_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the snake's moving direction.
        
        Args:
            direction: A tuple (dx, dy) representing the new direction
        """
        # Prevent 180-degree turns
        if (direction[0] * -1, direction[1] * -1) != self._direction:
            self._direction = direction
    
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has hit any of its segments, False otherwise
        """
        if len(self._segments) < 2:
            return False
            
        head = self._segments[0]
        # Check if head collides with any segment except the head itself
        for segment in self._segments[1:]:
            if head == segment:
                return True
        return False
    
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting coordinates of the snake's head
        """
        self._segments = [initial_position]
        self._direction = (10, 0)