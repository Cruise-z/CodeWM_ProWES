"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the game logic and manages the game state."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default settings.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._game_over = False
        self._score = 0
        
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value.
        """
        return self._score
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a basic game flow
        try:
            # Initialize game state
            self._game_over = False
            self._score = 0
            
            # Simulate one game tick
            self._update_game_state()
            
            # Check if game should continue
            if not self._game_over:
                return "Game running"
            else:
                return "Game over"
                
        except Exception as e:
            return f"Error during game execution: {str(e)}"
            
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking, and food generation.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if Collision.check_collision(self._snake, self._food, 
                                   self._grid_width, self._grid_height):
            # Handle collision
            if Collision.check_food_collision(self._snake, self._food):
                # Snake ate food
                self._snake.grow()
                self._score += 10
                self._food.generate_food()
            elif (Collision.check_self_collision(self._snake) or 
                  Collision.check_boundary_collision(self._snake, 
                                                   self._grid_width, 
                                                   self._grid_height)):
                # Snake collided with itself or boundary
                self._game_over = True
                
    def change_snake_direction(self, new_direction: Tuple[int, int]) -> str:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: Tuple (dx, dy) representing the new direction.
                          Valid values are (-1, 0), (1, 0), (0, -1), (0, 1).
                          
        Returns:
            str: Status message indicating the result of the direction change.
        """
        return self._snake.change_direction(new_direction)
        
    def get_game_state(self) -> dict:
        """
        Get the current game state.
        
        Returns:
            dict: Dictionary containing current game state information.
        """
        return {
            "snake_segments": self._snake.segments,
            "food_position": self._food.position,
            "game_over": self._game_over,
            "score": self._score
        }