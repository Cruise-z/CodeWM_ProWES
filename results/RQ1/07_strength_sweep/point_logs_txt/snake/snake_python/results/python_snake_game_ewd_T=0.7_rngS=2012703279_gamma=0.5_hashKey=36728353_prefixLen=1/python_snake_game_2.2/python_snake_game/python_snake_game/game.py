"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and manages the interaction
between game entities like Snake, Food, and Collision detection.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the snake game lifecycle."""
    
    def __init__(self, 
                 screen_size: Tuple[int, int] = (800, 600),
                 grid_size: Tuple[int, int] = (40, 30),
                 initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
            grid_size: The dimensions of the game grid (width, height)
            initial_speed: Initial game speed (frames per second)
        """
        # Game settings
        self._screen_size = screen_size
        self._grid_size = grid_size
        self._initial_speed = initial_speed
        
        # Game entities
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision()
        
        # Game state
        self._score = 0
        self._game_over = False
        self._paused = False
        
        # Initialize pygame display
        pygame.display.set_mode(screen_size)
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ('quit', 'game_over')
        """
        # Initialize pygame clock
        clock = pygame.time.Clock()
        
        # Main game loop
        while not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    return "quit"
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_p:
                        self._paused = not self._paused
                    elif event.key == pygame.K_r and self._game_over:
                        self.reset_game()
                    elif not self._paused and not self._game_over:
                        self._handle_input(event.key)
            
            # Update game state if not paused
            if not self._paused:
                self._update_game_state()
            
            # Render the game
            self._render_game()
            
            # Control game speed
            clock.tick(self._initial_speed)
        
        return "game_over"
    
    def _handle_input(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code
        """
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        if key in direction_map:
            self._snake.change_direction(direction_map[key])
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        snake_body = self._snake.get_body()
        food_position = self._food.get_position()
        grid_size = self._grid_size
        
        collision_result = self._collision.check_collision(
            snake_body, food_position, grid_size
        )
        
        # Handle collisions
        if collision_result['snake_food_collision']:
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
        elif collision_result['snake_self_collision'] or \
             collision_result['out_of_bounds_collision']:
            self._game_over = True
        
        # Check if food was eaten (alternative way)
        if self._collision.check_food_collision(snake_body, food_position):
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
        elif self._collision.check_self_collision(snake_body):
            self._game_over = True
    
    def _render_game(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw food
        food_pos = self._food.get_position()
        food_color = self._food.get_color()
        pygame.draw.rect(
            pygame.display.get_surface(),
            food_color,
            pygame.Rect(
                food_pos[0] * (self._screen_size[0] // self._grid_size[0]),
                food_pos[1] * (self._screen_size[1] // self._grid_size[1]),
                self._screen_size[0] // self._grid_size[0],
                self._screen_size[1] // self._grid_size[1]
            )
        )
        
        # Draw snake
        snake_body = self._snake.get_body()
        segment_width = self._screen_size[0] // self._grid_size[0]
        segment_height = self._screen_size[1] // self._grid_size[1]
        
        for i, segment in enumerate(snake_body):
            rect = pygame.Rect(
                segment[0] * segment_width,
                segment[1] * segment_height,
                segment_width,
                segment_height
            )
            # Head is a different color
            color = (0, 255, 0) if i == 0 else (0, 200, 0)
            pygame.draw.rect(pygame.display.get_surface(), color, rect)
        
        # Update display
        pygame.display.flip()
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.reset()
        self._score = 0
        self._game_over = False
        self._paused = False
    
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current game score
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over
    
    def is_paused(self) -> bool:
        """
        Check if the game is paused.
        
        Returns:
            True if game is paused, False otherwise
        """
        return self._paused