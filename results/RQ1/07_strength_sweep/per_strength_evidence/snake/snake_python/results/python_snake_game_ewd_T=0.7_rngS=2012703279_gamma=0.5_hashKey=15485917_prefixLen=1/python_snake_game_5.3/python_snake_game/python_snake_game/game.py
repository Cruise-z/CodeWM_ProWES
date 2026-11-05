"""
Game orchestration module for the Snake game.

This module implements the main game loop and orchestrates the
various components of the Snake game including the snake, food,
and collision detection.
"""

from typing import Tuple, List
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game components.
    
    This class manages the game loop, handles user input, updates
    game state, and renders the game elements.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Number of grid cells horizontally
            grid_height: Number of grid cells vertically
            segment_size: Size of each grid cell in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
        # Initialize pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Initialize game components
        self._snake = Snake((self._grid_width // 2 * segment_size, 
                           self._grid_height // 2 * segment_size), segment_size)
        self._food = Food(grid_width, grid_height, segment_size)
        self._collision = Collision(screen_width, screen_height, segment_size)
        
        # Game state
        self._game_over = False
        self._score = 0
        self._clock = pygame.time.Clock()
        
        # Generate initial food
        self._food.generate_food(self._snake.get_all_segments())

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Handles events, updates game state, and renders the game.
        Returns when the game ends.
        
        Returns:
            A string indicating the final game status
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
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
                self._update_game_state()
                
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        return "game_over"

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Get current snake head and segments
        snake_head = self._snake.get_head_position()
        snake_segments = self._snake.get_all_segments()
        food_position = self._food.get_position()
        
        # Check for collisions
        collision_type = self._collision.check_collision(
            snake_head, snake_segments, food_position)
        
        # Handle different collision types
        if collision_type == 'self':
            self._game_over = True
        elif collision_type == 'food':
            # Snake ate food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(snake_segments)
        elif collision_type == 'boundary':
            self._game_over = True

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_all_segments():
            pygame.draw.rect(self._screen, (0, 255, 0),
                           pygame.Rect(segment[0], segment[1], 
                                     self._segment_size, self._segment_size))
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(self._screen, (255, 0, 0),
                       pygame.Rect(food_pos[0], food_pos[1], 
                                 self._segment_size, self._segment_size))
        
        # Update display
        pygame.display.flip()