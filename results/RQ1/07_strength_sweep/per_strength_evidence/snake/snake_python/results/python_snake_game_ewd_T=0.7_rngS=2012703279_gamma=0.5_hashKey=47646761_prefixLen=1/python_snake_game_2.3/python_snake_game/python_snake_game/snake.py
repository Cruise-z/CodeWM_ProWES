"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import Tuple, List
import pygame


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake consists of a head and body segments. It can move in four directions
    and grows when it eats food.
    """
    
    def __init__(self, initial_position: Tuple[int, int], 
                 segment_size: int = 20) -> None:
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake head (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self.body: List[Tuple[int, int]] = [initial_position]
        self.direction = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the previous segment's position.
        """
        # Get the current head position
        head_x, head_y = self.body[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self.direction[0] * self.segment_size
        new_head_y = head_y + self.direction[1] * self.segment_size
        
        # Insert new head position at the beginning of the body list
        self.body.insert(0, (new_head_x, new_head_y))
        
        # Remove the last segment (unless we're growing)
        # This is handled in the grow method when needed
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        # Add a new segment at the tail position
        # We duplicate the last segment to extend the snake
        if len(self.body) > 0:
            tail_x, tail_y = self.body[-1]
            self.body.append((tail_x, tail_y))
            
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: New direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns (can't go opposite to current direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            Position of the snake head as (x, y) tuple
        """
        return self.body[0]
        
    def get_body_positions(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake segments.
        
        Returns:
            List of positions for each segment
        """
        return self.body.copy()
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        # Get the head position
        head = self.body[0]
        
        # Check if head collides with any body segment (excluding head itself)
        for segment in self.body[1:]:
            if segment == head:
                return True
                
        return False
        
    def reset(self, initial_position: Tuple[int, int]) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake head (x, y)
        """
        self.body = [initial_position]
        self.direction = (1, 0)