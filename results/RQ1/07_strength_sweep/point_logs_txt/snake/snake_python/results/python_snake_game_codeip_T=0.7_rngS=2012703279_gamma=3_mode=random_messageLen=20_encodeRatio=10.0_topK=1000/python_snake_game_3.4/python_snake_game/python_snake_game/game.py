"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the game with specified grid size and snake start position.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
            initial_snake_position: The starting position of the snake head (x, y).
        """
        self._grid_width, self._grid_height = grid_size
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision_detector = Collision(grid_size)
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
        while not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_over = True
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for direction changes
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
            self._draw_game(screen, cell_size)
            
            # Control game speed
            clock.tick(10)  # 10 frames per second
        
        # Clean up pygame
        pygame.quit()
        
        # Return game status
        return "Game Over" if self._game_over else None
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = self._collision_detector.check_collision(
            self._snake, self._food
        )
        
        # Handle different collision types
        if collision_result == "self" or collision_result == "boundary":
            self._game_over = True
        elif collision_result == "food":
            # Snake ate food - grow snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _draw_game(self, screen, cell_size: int) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
            cell_size: Size of each grid cell in pixels.
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        snake_body = self._snake.get_body_positions()
        for segment in snake_body:
            x, y = segment
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color
                (x * cell_size, y * cell_size, cell_size, cell_size)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        x, y = food_pos
        pygame.draw.rect(
            screen, 
            (255, 0, 0),  # Red color
            (x * cell_size, y * cell_size, cell_size, cell_size)
        )
        
        # Update display
        pygame.display.flip()
    
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score.
        """
        return self._score
    
    def reset_game(self, initial_snake_position: Tuple[int, int] = (10, 10)) -> None:
        """
        Reset the game to its initial state.
        
        Args:
            initial_snake_position: The starting position of the snake head (x, y).
        """
        self._snake.reset(initial_snake_position)
        self._food.generate_food()
        self._game_over = False
        self._score = 0