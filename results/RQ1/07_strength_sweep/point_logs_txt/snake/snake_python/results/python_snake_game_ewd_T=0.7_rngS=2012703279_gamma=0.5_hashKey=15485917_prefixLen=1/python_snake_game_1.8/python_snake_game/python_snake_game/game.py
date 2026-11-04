"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        # Game configuration
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
        # Game components
        self._snake = Snake(
            initial_position=(self._grid_width // 2 * segment_size, 
                             self._grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self._food = Food(grid_width, grid_height, segment_size)
        self._collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the outcome of the game ("game_over" or "quit")
        """
        # Initialize game state
        self._game_over = False
        self._score = 0
        
        # Generate initial food
        self._food.generate_food(self._snake.get_all_segments())
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
                        
            # Update game state
            if not self._game_over:
                # Move the snake
                self._snake.move()
                
                # Check for collisions
                head_position = self._snake.get_head_position()
                snake_segments = self._snake.get_all_segments()
                food_position = self._food.get_position()
                
                # Check boundary collision
                if self._collision.check_collision_with_boundaries(head_position):
                    self._game_over = True
                    
                # Check self collision
                if self._collision.check_collision_with_self(snake_segments):
                    self._game_over = True
                    
                # Check food collision
                if self._collision.check_collision_with_food(head_position, food_position):
                    # Grow snake and generate new food
                    self._snake.grow()
                    self._score += 1
                    self._food.generate_food(self._snake.get_all_segments())
                    
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        # Clean up and return result
        pygame.display.quit()
        pygame.quit()
        return "game_over" if self._game_over else "quit"
        
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_all_segments():
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
            
        # Draw food
        if not self._food.is_eaten():
            food_pos = self._food.get_position()
            pygame.draw.rect(
                self._screen,
                (255, 0, 0),  # Red color
                pygame.Rect(food_pos[0], food_pos[1], self._segment_size, self._segment_size)
            )
            
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()