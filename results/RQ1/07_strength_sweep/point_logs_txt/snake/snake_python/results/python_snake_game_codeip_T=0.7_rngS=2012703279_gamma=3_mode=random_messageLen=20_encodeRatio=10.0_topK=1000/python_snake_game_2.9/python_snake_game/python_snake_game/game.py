"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, manages the snake and food objects,
and coordinates game state transitions.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Orchestrates the main game logic and state management."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the game with default or provided settings.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
            initial_snake_position: Starting position of the snake head (x, y).
        """
        self._grid_width, self._grid_height = grid_size
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        self._game_over = False
        self._score = 0
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if unsuccessful.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 20
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw(screen, cell_size)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        if self._game_over:
            return "game_over"
        return "success"
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = self._collision.check_collision(self._snake, self._food)
        
        # Handle collision results
        if collision_result == "self" or collision_result == "boundary":
            self._game_over = True
        elif collision_result == "food":
            # Grow snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _draw(self, screen, cell_size: int) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
            cell_size: Size of each grid cell in pixels.
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_body():
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0] * cell_size, segment[1] * cell_size, 
                           cell_size, cell_size)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0] * cell_size, food_pos[1] * cell_size, 
                       cell_size, cell_size)
        )
        
        # Update display
        pygame.display.flip()