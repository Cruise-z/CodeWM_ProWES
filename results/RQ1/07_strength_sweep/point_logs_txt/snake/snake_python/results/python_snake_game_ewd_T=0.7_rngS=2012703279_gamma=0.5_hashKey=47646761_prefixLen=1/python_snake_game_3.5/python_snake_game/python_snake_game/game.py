"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing
game components, handling game events, updating game state, and rendering
the game画面.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Manages the overall game state and flow.
    
    This class orchestrates the snake, food, and collision components
    to create a complete snake game experience.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: The width of the game grid (default: 20)
            grid_height: The height of the game grid (default: 15)
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._score = 0
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, handles events, updates game state,
        and renders the game display.
        
        Returns:
            A string describing the final game result
        """
        # Initialize pygame display
        screen_width = self._grid_width * 20
        screen_height = self._grid_height * 20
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
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update_game_state()
            
            # Render the game
            self._render(screen)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        # Return game result
        if self._game_over:
            return f"Game Over! Final Score: {self._score}"
        else:
            return "Game terminated normally"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input to control snake direction.
        
        Args:
            key: The pressed key code
        """
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Update snake direction if valid key pressed
        if key in direction_map:
            self._snake.change_direction(direction_map[key])
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = self._collision.check_collision(self._snake, self._food)
        
        # Handle different collision results
        if collision_result == "self_collision" or collision_result == "boundary_collision":
            self._game_over = True
        elif collision_result == "food_collision":
            # Increase score
            self._score += 10
            
            # Grow the snake
            self._snake.grow()
            
            # Regenerate food
            self._food.regenerate_food(self._snake.get_segments())
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(
                    segment[0] * 20,
                    segment[1] * 20,
                    20,
                    20
                )
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(
                food_pos[0] * 20,
                food_pos[1] * 20,
                20,
                20
            )
        )
        
        # Update display
        pygame.display.flip()