"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing
game components, running the main game loop, handling user input,
and coordinating game state changes.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the game state and flow.
    
    This class manages the game's main loop, user input handling,
    and coordination between the snake, food, and collision detection.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (100, 100)):
        """
        Initialize the game with default settings.
        
        Args:
            grid_size: The dimensions of the game grid as (width, height)
            initial_snake_position: Starting position of the snake's head
        """
        self._grid_size = grid_size
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        self._game_over = False
        self._score = 0

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the final game status
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        cell_size = 20
        width = self._grid_size[0] * cell_size
        height = self._grid_size[1] * cell_size
        screen = pygame.display.set_mode((width, height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        while not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_over = True
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs for direction changes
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
            
            # Control the frame rate
            clock.tick(10)  # 10 frames per second
            
        # Clean up
        pygame.quit()
        return "game_over"

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking,
        and food generation when needed.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_type = self._collision.check_collision(self._snake, self._food)
        
        # Handle different collision types
        if collision_type == "wall" or collision_type == "self":
            self._game_over = True
        elif collision_type == "food":
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1

    def _draw(self, screen: pygame.Surface, cell_size: int) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
            cell_size: Size of each grid cell in pixels
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            rect = pygame.Rect(
                segment[0] * cell_size,
                segment[1] * cell_size,
                cell_size,
                cell_size
            )
            pygame.draw.rect(screen, (0, 255, 0), rect)
        
        # Draw the food
        food_rect = pygame.Rect(
            self._food.position[0] * cell_size,
            self._food.position[1] * cell_size,
            cell_size,
            cell_size
        )
        pygame.draw.rect(screen, (255, 0, 0), food_rect)
        
        # Update the display
        pygame.display.flip()