"""
Game orchestration module for the Python Snake Game.

This module handles the overall game lifecycle, including initializing
game components, managing the game loop, and coordinating interactions
between the snake, food, and collision detection.
"""

import pygame
from typing import Optional, Tuple

from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the game lifecycle and manages game components.
    
    This class initializes the game state, runs the main game loop,
    handles user input, and coordinates interactions between game entities.
    """
    
    def __init__(self, 
                 grid_size: Tuple[int, int] = (20, 20),
                 initial_snake_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the game with specified grid size and snake starting position.
        
        Args:
            grid_size: Tuple of (width, height) representing the game grid dimensions
            initial_snake_position: Tuple of (x, y) coordinates for the snake's head
        """
        self._grid_size = grid_size
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision = Collision()
        self._game_over = False
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode((grid_size[0] * 20, grid_size[1] * 20))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game status message or None if successful.
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction("RIGHT")
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game()
            
            # Control game speed
            self._clock.tick(10)
        
        pygame.quit()
        return None
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_collision(self._snake, self._food, self._grid_size):
            self._game_over = True
            return
        
        # Check if snake ate the food
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            # Generate new food
            self._food.generate_food()
    
    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        """
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),
                pygame.Rect(segment[0] * 20, segment[1] * 20, 20, 20)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),
            pygame.Rect(
                self._food.position[0] * 20,
                self._food.position[1] * 20,
                20,
                20
            )
        )
        
        # Update display
        pygame.display.flip()
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.reset(self._grid_size)
        self._game_over = False