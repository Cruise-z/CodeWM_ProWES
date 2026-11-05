"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game state, including the snake, food, and
    collision detection, and controls the main game loop.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
        self._score = 0
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # In a real implementation, this would contain the pygame game loop
        # For now, we'll simulate a simple game flow
        try:
            # Initialize game state
            self._reset_game()
            
            # Simulate a few game steps
            self._simulate_game_step()
            self._simulate_game_step()
            self._simulate_game_step()
            
            return None
        except Exception as e:
            return str(e)
    
    def _reset_game(self) -> None:
        """Reset the game state to initial conditions."""
        self._snake = Snake()
        self._food = Food(self._grid_width, self._grid_height)
        self._collision = Collision(self._grid_width, self._grid_height)
        self._game_over = False
        self._score = 0
    
    def _simulate_game_step(self) -> None:
        """Simulate a single game step."""
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        head_position = self._snake.get_head()
        
        # Check wall collision
        if self._collision.check_wall_collision(head_position):
            self._game_over = True
            return
            
        # Check self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
            return
            
        # Check food collision
        if self._collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._score += 1
            self._food.generate_food(self._snake.get_body())
    
    def get_game_state(self) -> dict:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing the current game state information.
        """
        return {
            "snake_body": self._snake.get_body(),
            "food_position": self._food.get_position(),
            "game_over": self._game_over,
            "score": self._score
        }
    
    def change_snake_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: A tuple representing the new direction (dx, dy).
        """
        self._snake.change_direction(direction)
    
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score.
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over